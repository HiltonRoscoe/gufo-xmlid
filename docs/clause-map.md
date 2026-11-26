# xml:id Version 1.0, 9 September 2005

Pinned copy: `references/REC-xml-id-20050909.html`. W3C Recommendation. Namespace `https://hiltonroscoe.com/ns/gufo/xmlid#`. Prefix `xmlid`.

The errata page amends this recommendation. The substantive entries of 10 March 2010 correct non-normative appendix D. They do not add an attribute class. The editorial entry of 6 October 2009 corrects a sentence of non-normative appendix E.

## Incorporated documents

The edition test is T2 or T4 for every row. No row is an edition match. “Latest version” is not an edition match. T3 does not apply. The spine imports gUFO and markup only.

| Document | Cited edition | Modeled edition | Row |
|---|---|---|---|
| XML Information Set | XML Information Set (Second Edition), 2004 | XML Information Set (Second Edition), 4 February 2004 | T2. Citation in `ontology/references.ttl`. `markup:alignsWith` in `ontology/alignment.ttl`. Not an import. Not a subclass. The infoset classes and properties are not redeclared. |
| XML 1.0 | XML 1.0 (Third Edition), 2004 | XML 1.0 (Fifth Edition, 26 November 2008) | T2. Same treatment. No declaration of `xml1:Element`. An xml:id attribute narrows `xml1:Attribute` only where every attribute axiom holds and this test passes. This test does not pass. |
| XML 1.1 | XML 1.1, 2004 | XML 1.1 (Second Edition), 16 August 2006 | T2. Not an import. This ontology has no element class. |
| Namespaces in XML | Namespaces in XML, 1999 | Namespaces in XML 1.0 (Third Edition, 8 December 2009) | T2. The NCName grammar stays with that owner. |
| Namespaces in XML 1.1 | Namespaces in XML 1.1, 2004 | none | T4. The 1.0 ontology is not a model of this edition. |
| RFC 2119 | RFC 2119, 1997 | none | T4. |
| XML Schema Part 1 | Structures, 2001 | none | T4. Non-normative. |
| SOAP 1.2 Part 1 | 2003 | none | T4. Non-normative. |
| Canonical XML 1.0 | the version named in appendix C | none | T4. Non-normative. |
| Exclusive XML Canonicalization 1.0 | the version named in appendix C | none | T4. Non-normative. |

## Attribute and uniqueness

No class axiom of `xml1:Attribute` is false of an xml:id attribute. It is an intrinsic mode and a named aspect of an element other than type and content. It has no uniqueness restriction. Uniqueness of ID values, and one ID attribute on an element, are validity-constraint individuals in the XML ontology, not axioms of the attribute class. xml:id processing does not impose one ID-typed attribute on an element.

A narrowing, had the edition test passed, would be a `gufo:SubKind`, because a `gufo:Kind` cannot specialize a `gufo:Kind`. The edition test failed first. `xmlid:XmlIdAttribute` is its own `gufo:Kind` of `gufo:IntrinsicMode`. `ontology/alignment.ttl` states `markup:alignsWith` to `xml1:Attribute` and to `infoset:AttributeInformationItem`.

The attribute information item is an abstract description. That axiom is false of the xml:id attribute, which is an intrinsic mode. The alignment is not a subclass.

`xmlid:IdUniquenessConstraint` is a `markup:Constraint`. It is disjoint with `xmlid:XmlIdAttribute`. It is not a second attribute class.

## Modules

| Construct | Relation | Where it is written |
|---|---|---|
| gUFO | Import | The spine |
| markup | Import | The spine. `alignsWith` stays declared there |
| Information set, XML 1.0, XML 1.1, Namespaces | Edition test failed | Citation and, for the attribute, alignment. No import |
| xml:id attribute, processor, events, constraints | Domain classes | `ontology/processing.ttl` |

Every class names the particular first, then the stereotype. The processor is the only `gufo:Kind` of `gufo:Object`, and its comment contains "no finer gUFO class". The assignment, the normalization, and the report are events. No class is a relator. No class is a quality. The attribute is not an element.

| Phase | Module | What is in this revision |
|---|---|---|
| P1 | `ontology/foundational.ttl` | Spine. No domain class. |
| P2 | `ontology/processing.ttl` | The language, the attribute, the processor, the events, and the constraints. |
| P2 | `ontology/alignment.ttl` | `markup:alignsWith` for the same idea. |
| P2 | `ontology/references.ttl` | Citation records. Not in the reasoned graph. |

## Leaves

| Number | Leaf | Addressed by |
|---|---|---|
| 1 | Introduction | `XmlIdLanguage` |
| 2 | Terminology | `XmlIdProcessor` |
| 3 | Syntax | `XmlIdAttribute` |
| 4 | Processing xml:id Attributes | Normalization, assignment, and the three constraints |
| 5 | Informing the Application | `AssignmentReport` |
| 6 | Errors | `XmlIdError` |
| 7.1 | Conformance to xml:id | `XmlIdConformance` |
| 7.2 | XML Information Set Conformance | Recorded. The items and properties stay with the infoset owner |
| 8 | Extensibility | `NoExtension` |
| A | References | Recorded as citation individuals |
| B | References (Non-Normative) | Recorded |
| C | Impact on Canonicalization | Recorded. No constraint of this recommendation |
| D.1–D.3 | Validation technologies | Recorded. The declared-type rule is on clause 4 |
| E | Attribute Value Normalization on IDs | Recorded. The step is `IdValueNormalization` on clause 4 |
