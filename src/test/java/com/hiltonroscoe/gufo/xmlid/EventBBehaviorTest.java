package com.hiltonroscoe.gufo.xmlid;

import com.hiltonroscoe.gufo.harness.eventb.CamilleToRodin;
import com.hiltonroscoe.gufo.harness.eventb.EventBText;
import org.junit.jupiter.api.Test;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * The Camille developments and the coverage registry.
 * The character equality and the constraint-failure guard are the formulas
 * EventBText rejects. They are not rewritten as flags.
 */
class EventBBehaviorTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final String VOCABULARY = "https://hiltonroscoe.com/ns/gufo/eventb-coverage#";
    private static final String CHARACTERS =
            "∀i·i∈Index∧leading(literalValue,i)⇒removed(i)";
    private static final String CONSTRAINT_FAILURE =
            "¬(ncName(normalizedValue)∧declaredType(attribute)=id∧unique(normalizedValue))";
    private static final Pattern ROW = Pattern.compile(
            "(?m)^(xmlid:EventB-[A-Za-z0-9_-]+ a ebcov:EventBCoverage ;.*?)(?=^xmlid:EventB-|\\z)",
            Pattern.DOTALL);

    @Test
    void developmentsMatchTheRegistry() throws Exception {
        String registry = Files.readString(ROOT.resolve("eventb/behavior-coverage.ttl"), StandardCharsets.UTF_8);
        assertTrue(registry.contains("owl:imports <" + VOCABULARY + ">"));
        assertRejection(CHARACTERS, registry);
        assertRejection(CONSTRAINT_FAILURE, registry);
        assertFalse(registry.contains("phase ≔ erred"), "the rejected error guard was weakened to a phase");
        assertFalse(registry.contains("spacesCollapsed"), "the rejected character equality was weakened to a flag");

        Path normalization = ROOT.resolve("eventb/value-normalization");
        Path assignment = ROOT.resolve("eventb/id-assignment");
        String normalizationText = textOf(normalization);
        String assignmentText = textOf(assignment);
        assertFalse(normalizationText.contains(CHARACTERS));
        assertFalse(normalizationText.contains("¬"));
        assertFalse(normalizationText.contains("∀"));
        assertFalse(assignmentText.contains(CONSTRAINT_FAILURE));
        assertFalse(assignmentText.contains("¬"));
        assertFalse(assignmentText.contains("satisfied"));

        assertEquals(
                List.of("phase=literal", "attribute∈Attribute", "processor∈Processor"),
                guards(normalization.resolve("ValueNormalization.camille")));
        assertEquals(List.of("phase ≔ normalized"), actions(normalization.resolve("ValueNormalization.camille")));
        assertEquals(
                List.of(
                        "phase=pending",
                        "attribute∈Attribute",
                        "processor∈Processor",
                        "normalized∈BOOL",
                        "normalized=TRUE"),
                guards(assignment.resolve("IdAssignment.camille")));
        assertEquals(List.of("phase ≔ assigned"), actions(assignment.resolve("IdAssignment.camille")));

        Set<String> normalizationRows = check(registry, normalization, Set.of(
                "XmlIdNormalization.buc", "ValueNormalization.bum", "ValueNormalization_flag.bum"));
        assertTrue(normalizationRows.contains("xmlid:EventB-normalize"));
        assertTrue(normalizationRows.contains("xmlid:EventB-normalization-characters"));
        assertFalse(normalizationRows.contains("xmlid:EventB-assign"));

        Set<String> assignmentRows = check(registry, assignment, Set.of(
                "XmlIdAssignment.buc", "IdAssignment.bum", "IdAssignment_flag.bum"));
        assertTrue(assignmentRows.contains("xmlid:EventB-assign"));
        assertTrue(assignmentRows.contains("xmlid:EventB-constraint-error"));
        assertFalse(assignmentRows.contains("xmlid:EventB-normalize"));

        walkNormalization();
        walkAssignment();
        assertReasonedModulesOmitTheVocabulary();
    }

    private static void assertRejection(String formula, String registry) {
        IllegalArgumentException rejected = assertThrows(
                IllegalArgumentException.class, () -> EventBText.parsePredicate(formula));
        assertTrue(registry.contains(rejected.getMessage()), rejected.getMessage());
    }

    private static Set<String> check(String registry, Path source, Set<String> components) throws Exception {
        Path generated = Files.createTempDirectory("xmlid-eventb");
        CamilleToRodin.translate(source, generated);
        return EventBText.check(generated, rowsFor(registry, components), "xmlid:EventB-");
    }

    private static String rowsFor(String registry, Set<String> components) {
        Matcher rows = ROW.matcher(registry);
        StringBuilder kept = new StringBuilder();
        while (rows.find()) {
            String row = rows.group(1);
            boolean formal = row.contains("ebcov:status \"context\"")
                    || row.contains("ebcov:status \"machine\"")
                    || row.contains("ebcov:status \"refinement\"");
            if (!formal || components.stream().anyMatch(component ->
                    row.contains("ebcov:rodinComponent \"" + component + "\""))) {
                kept.append(row);
                if (!row.endsWith("\n")) {
                    kept.append('\n');
                }
            }
        }
        return kept.toString();
    }

    private static void walkNormalization() {
        State start = new State("literal", false);
        assertTrue(normalizationGlue(start));
        assertTrue(normalizationEnabled(start));
        State done = normalizationEnabled(start) ? new State("normalized", true) : start;
        assertEquals(new State("normalized", true), done);
        assertTrue(normalizationGlue(done));
        assertFalse(normalizationEnabled(done));
    }

    private static void walkAssignment() {
        State start = new State("pending", false);
        assertTrue(assignmentGlue(start));
        assertFalse(assignmentEnabled(start, false));
        assertTrue(assignmentEnabled(start, true));
        State done = new State("assigned", true);
        assertTrue(assignmentGlue(done));
        assertFalse(assignmentEnabled(done, true));
        assertFalse(assignmentEnabled(done, false));
    }

    private static boolean normalizationEnabled(State state) {
        return state.phase.equals("literal");
    }

    private static boolean normalizationGlue(State state) {
        return state.phase.equals("normalized") == state.flag;
    }

    private static boolean assignmentEnabled(State state, boolean normalized) {
        return state.phase.equals("pending") && normalized;
    }

    private static boolean assignmentGlue(State state) {
        return state.phase.equals("assigned") == state.flag;
    }

    private static void assertReasonedModulesOmitTheVocabulary() throws Exception {
        List<Path> reasoned = new ArrayList<>();
        try (Stream<Path> ontology = Files.list(ROOT.resolve("ontology"));
                Stream<Path> questions = Files.list(ROOT.resolve("cq"))) {
            ontology.filter(path -> path.toString().endsWith(".ttl")).forEach(reasoned::add);
            questions.filter(path -> path.toString().endsWith(".ttl")).forEach(reasoned::add);
        }
        assertFalse(reasoned.isEmpty());
        for (Path file : reasoned) {
            String text = Files.readString(file, StandardCharsets.UTF_8);
            assertFalse(text.contains(VOCABULARY), file.toString());
        }
    }

    private static String textOf(Path directory) throws Exception {
        StringBuilder text = new StringBuilder();
        try (Stream<Path> files = Files.list(directory)) {
            for (Path file : files.filter(path -> path.toString().endsWith(".camille")).toList()) {
                text.append(Files.readString(file, StandardCharsets.UTF_8));
            }
        }
        return text.toString();
    }

    private static List<String> guards(Path camille) throws Exception {
        return formulas(camille, "@grd_");
    }

    private static List<String> actions(Path camille) throws Exception {
        return formulas(camille, "@act_");
    }

    private static List<String> formulas(Path camille, String labelPrefix) throws Exception {
        List<String> found = new ArrayList<>();
        for (String line : Files.readAllLines(camille, StandardCharsets.UTF_8)) {
            String trimmed = line.trim();
            if (!trimmed.startsWith(labelPrefix)) {
                continue;
            }
            int space = trimmed.indexOf(' ');
            String formula = space < 0 ? "" : trimmed.substring(space + 1).trim();
            int comment = formula.indexOf("/*");
            if (comment >= 0) {
                formula = formula.substring(0, comment).trim();
            }
            found.add(formula);
        }
        return found;
    }

    private record State(String phase, boolean flag) {
    }
}
