# gUFO-xml:id

A gUFO specification ontology. Namespace `https://hiltonroscoe.com/ns/gufo/xmlid#`. Turtle prefix `xmlid`.

The gate is `com.hiltonroscoe.gufo:gufo-harness`. This repository does not vendor gUFO or the gUFO shapes. `Bundled.gufoOntology()` and `Bundled.gufoShapes()` supply them. Manifest and registry terms are `https://hiltonroscoe.com/ns/gufo/coverage#`, prefix `cov`, from `com.hiltonroscoe.gufo:gufo-coverage`. Clause and coverage individuals stay in this namespace. The spine declares `cov:clauseNumber` and does not import the vocabulary.

Pinned edition: xml:id Version 1.0, W3C Recommendation 9 September 2005, in `references/REC-xml-id-20050909.html`. The gate re-extracts that file and compares it with `ontology/extracted-manifest.txt` and `ontology/provisions.tsv`. Incorporated documents and the edition test are in `docs/clause-map.md`. The spine imports gUFO and markup only. The information set is cited, not imported: the recommendation names the Second Edition of 2004 at the undated latest-version address, and the infoset ontology models the Second Edition of 4 February 2004.


```powershell
.\ci\gate.ps1
```

The gate is the OWL 2 DL profile, HermiT consistency and coherence, gUFO SHACL, the competency catalog, and a coverage entry for every leaf. `cq/foundational-cq.ttl` is the question list. A negative is an inconsistency probe or an asserted `owl:disjointWith`. A phase passes only when all of them pass. The sibling checkout `../gufo-markup` supplies the markup import.

Definitions in the Turtle are original wording. `xmlid:specQuote` is declared and unused.

When the gate fails, use `skills/ontology-inconsistency-triage/`. Fix a modeling error. Stop when the specification text does not force the reading.

## Event-B

Behavioral sentences are Camille text under `eventb/`. The registry is `eventb/behavior-coverage.ttl`. It imports the Event-B coverage vocabulary and does not import the processing module. The reasoned Turtle does not name that vocabulary.

The closure of `https://hiltonroscoe.com/ns/gufo/xmlid#processing` is that module, the spine, gUFO, and markup. Markup has no Event-B model. These developments do not import one. gufo-xml1.0 at `7cf79420a84b4269eefcb16cccf55d3fd5778bee` and gufo-infoset at `80424e018064bd94ff35aa3b9848e4ab283a1396` are already on main and are not restated. The infoset repository has no Event-B model. This module does not import the infoset, XML, XML 1.1, or Namespaces.

`eventb/value-normalization/` is the assurance that every xml:id attribute is normalized, including when a parser did not treat it as type ID. `eventb/id-assignment/` performs ID type assignment with that normalized value, including when a constraint fails. The character equality and the constraint-failure error are recorded: EventBText rejects those formulas, and they are not replaced by a flag. Rodin runs on pull requests as `eventb / rodin`. That job is not a required check. The ontology gate is unchanged.


```
references/                    pinned edition
ontology/foundational.ttl      Phase 1 spine. Imports gUFO and markup. No domain class
ontology/processing.ttl        The attribute, the processor, the events, and the constraints
ontology/alignment.ttl         markup:alignsWith. Not an import
ontology/references.ttl        Citation records. Not in the reasoned graph
ontology/clauses.ttl           leaf manifest
ontology/coverage.ttl          one Coverage- entry per leaf
eventb/                        Camille developments and the coverage registry
docs/clause-map.md             clause to phase map, including the edition rows
```

The repository was generated from `gufo-spec-archetype` `3f6325ee` with prefix `xmlid` and namespace `https://hiltonroscoe.com/ns/gufo/xmlid#`. `gufo-harness` is pinned at `5dcc208cdd1a5a9a20d4139408342d7806c3acdc`.
