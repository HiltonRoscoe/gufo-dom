---
name: ontologize-spec
description: >
  Build a spec-as-domain OWL ontology of a written specification (XML, HyTime,
  DSSSL, XSLT, XQuery, HTML, or another ISO/W3C/OASIS/RFC spec) by the gUFO
  method: clause map, phased modules, reasoner gate, and clause coverage.
  Choose how the new ontology refers to an existing one by the reference
  procedure below. A cited edition that is not the edition already axiomatized
  is a citation, not an import. The only alignment property is
  https://hiltonroscoe.com/ns/gufo/markup#alignsWith. Use when the user asks to
  ontologize a spec, start a HyTime, XML, DSSSL, XSLT, or XQuery ontology,
  align two markup ontologies, or says one standard refers to another. Use
  /ontologize-spec.
metadata:
  short-description: "Ontologize a spec and link it to others"
---

# Ontologize a specification

The specification is the domain. Language constructs are classes and individuals. A concrete schema, stylesheet, or document is an individual of those classes. The ontology is an alignment target and a ground-truth model of the language. It is not a validator that accepts or rejects arbitrary documents of that language.

Copy the method used for ISO 8879 in gufo-sgml. Do not invent a lighter gate for a "simpler" spec. Repository IRIs use `https://hiltonroscoe.com/ns/gufo/...`. Do not mint `w3id.org` IRIs.

When a gate fails, read `skills/ontology-inconsistency-triage/SKILL.md` and follow it. Only a modeling error is fixed without asking. A reading of the spec that the text does not force is a stop.

## What gufo-markup owns

`https://hiltonroscoe.com/ns/gufo/markup#` is the middle ontology that exists. Read `gufo-markup/ontology/foundational.ttl` before adding a class. It owns only:

- publication: `markup:NormativePublication` and its subkinds (`markup:InternationalStandard`, `markup:Recommendation`, `markup:TechnicalCorrigendum`, `markup:Erratum`)
- roles of that one kind: `markup:ReferencedPublication`, `markup:HostSpecification`
- the formal language: `markup:FormalLanguage`, related by `markup:defines`
- the constraint and the violation: `markup:Constraint`, `markup:Violation`, `markup:violates`, `markup:violationSubject`
- `markup:amends`, from a corrigendum or an erratum to the publication it corrects
- the one alignment property, `markup:alignsWith`

Element, attribute, document, and parse stay in the specification ontology. So do content model, entity, declaration, document type, and conformance. A comment in gufo-sgml or gufo-xml that calls one of those a markup-generic candidate does not move the class. SGML-only constructs (delimiter roles, the SGML declaration, capacity and quantity sets) stay in the SGML ontology. Do not add a second publication kind. A specification error is a subclass of `markup:Violation`. A specification language is a subclass of `markup:FormalLanguage`. The publication that states the language is an object; the language is an abstract individual.

Every specification spine imports `http://purl.org/nemo/gufo#` and `https://hiltonroscoe.com/ns/gufo/markup#`. Those two imports are not reference-table rows.

## The one alignment property

Related, different identity uses one property and no other:

`https://hiltonroscoe.com/ns/gufo/markup#alignsWith`

Declare it once, in `gufo-markup/ontology/foundational.ttl`, and do not declare it again:

```turtle
markup:alignsWith a owl:ObjectProperty ;
    rdfs:label "aligns with"@en ;
    skos:definition "Relates a class to a class in another ontology that names the same idea under different constraints. The property does not imply subclass. It has no domain and no range."@en .
```

A specification module uses that IRI. It does not declare `xml1:alignsWith`, `xpath:alignsWith`, or any other `alignsWith`. Do not invent a second alignment predicate. If the markup file does not yet contain the declaration, add that one declaration there. Do not add a local declaration while waiting. An alignment triple does not copy axioms: the property has no domain and no range, and it is not `rdfs:subClassOf`.

## Pin the source, then the links

1. Name the edition and every document it incorporates by reference, including each alternative the text leaves implementation-defined. Write that list in the clause map before any class. Extract the text with the repo extractor. Build a leaf-clause manifest. Write a clause-to-phase map before any class.
2. For every incorporated document, and for every construct that also exists in an ontology already in the family, run the reference procedure below and write the chosen row in the module comment. Do this before the first axiom.
3. Definitions in committed Turtle are original wording. Record clause numbers and token names. Do not commit verbatim specification text.

`rdfs:subClassOf` means every axiom of the parent is true of the child. Use it only when that is actually the case. Pointing at another spec is not a reason to subclass. One spec usually needs several rows. Neither spec ontology depends on the other unless the row is an import.

## Reference procedure

Run the tests in order. The first test that matches is the row. Do not pick a later row because it sounds closer. Write the row in the clause map, then copy it into the module comment, before any axiom of the dependent spec.

Compare editions as follows. The cited edition is the bibliographic entry in the subject. If that entry names one dated edition, the cited edition is that title and date. If the entry says the edition is implementation-defined, or names an alternative the ontology does not model (XML 1.0 or XML 1.1, Namespaces or Namespaces 1.1), the cited edition is that alternative. It is not equal to any single modeled edition. The modeled edition is the edition string in the target ontology's spine comment. The strings match only when they name the same document, the same edition, and the same date, and the entry is not an implementation-defined alternative. "Use the latest version" does not make the strings match.

### Tests

**T1. Named shared model.** The document is one of the four owners below. The clause map names the owner IRI before any class of the dependent spec.

| Owner | IRI | Repository |
|---|---|---|
| Grove and property set | `https://hiltonroscoe.com/ns/gufo/grove#` | `HiltonRoscoe/gufo-grove` |
| XDM | `https://hiltonroscoe.com/ns/gufo/xdm#` | none |
| Functions and operators | `https://hiltonroscoe.com/ns/gufo/xpath-functions#` | none |
| Serialization | `https://hiltonroscoe.com/ns/gufo/serialization#` | none |

This list is closed. Do not add XPath 3.1, XML Schema, or the infoset to it. Do not satisfy the XDM row by importing `https://hiltonroscoe.com/ns/gufo/xpath10#`.

**The repository exists.** The row is shared model. The dependent `owl:imports` the owner IRI and does not declare those classes again in the specification namespace. Grove is this row. The spine in `gufo-grove/ontology/foundational.ttl` is the ontology `https://hiltonroscoe.com/ns/gufo/grove#`. HyTime and DSSSL `owl:imports` that IRI and use the grove classes. They do not re-axiomatize those classes in the HyTime or DSSSL namespace. A later grove module, such as `https://hiltonroscoe.com/ns/gufo/grove#dsssl-sgml-grove-plan`, imports that same IRI. Its classes stay in the grove namespace. `sgml:GrovePlan` and `sgml:GroveNode` remain the Cor.2 K.2.5.2 DTD-properties tree in the SGML ontology. The grove ontology does not reuse them.

**No repository.** The owner is still this row, and the module does not `owl:imports` the IRI. The leaves that would use those classes are `recorded`, with a rationale that names the missing owner. The module does not declare those classes in the specification namespace and does not assert individuals of them. XDM is the remaining example. The function library and serialization follow that example until a repository exists.

**T2. Cited edition is not the modeled edition.** An ontology exists, and the edition test above fails. This includes an ontology of edition A when the subject incorporates edition B of the same standard. The row is citation, not an import and not a subclass. The spine does not `owl:imports` that ontology. If the subject also has a construct of the same idea, state `markup:alignsWith` in an alignment module. That triple is not an import and not a subclass. Write both edition strings in the citation-record module. The individuals keep the shape of `gufo-dsssl/ontology/references.ttl`: a referenced publication, the cited edition on that individual, modeledBy the ontology document, and the modeled edition on that document. The predicates are `https://hiltonroscoe.com/ns/gufo/citation#citedEdition`, `https://hiltonroscoe.com/ns/gufo/citation#modeledBy`, and `https://hiltonroscoe.com/ns/gufo/citation#modeledEdition` (prefix `cit`). The citation-record module `owl:imports` `https://hiltonroscoe.com/ns/gufo/citation#`. A reasoned spine does not. The properties are bookkeeping and are not part of the domain T-box, so they stay out of the spine's reasoner. The citation-record module may import the specification spine. Do not declare those three properties in the specification namespace. Do not add `markup:modeledBy`. Do not import DSSSL in order to reuse `dsssl:modeledBy`. `xpath:modeledBy` on a class is not the pattern to copy. `markup:alignsWith` stays `https://hiltonroscoe.com/ns/gufo/markup#alignsWith`.

Two patterns already axiomatized, and no others:

- XPath 1.0 and XML. Appendix A cites the XML 1.0 recommendation of 10 February 1998. The erratum of 2 November 2005 lets a host use XML 1.1 lexical rules. gUFO-XML models the Fifth Edition of 26 November 2008. The XPath spine does not import `https://hiltonroscoe.com/ns/gufo/xml#`. `xpath:SourceDocument` is not a subclass of `xml1:Document`. `xpath:ElementNode` is not a subclass of `xml1:Element`.
- DSSSL and HyTime. Clause 3 of ISO/IEC 10179:1996 cites ISO/IEC 10744:1992. gUFO-HyTime models ISO/IEC 10744:1997. `dsssl:isoIec10744` has `dsssl:citedEdition "1992"` and `dsssl:modeledBy <https://hiltonroscoe.com/ns/gufo/hytime#>`. That ontology document has `dsssl:modeledEdition "1997"`. DSSSL does not import the HyTime ontology. Those three predicates are the ones that file declares in the DSSSL namespace. A new record keeps that shape of individuals and uses the citation IRIs.

**T3. The subject says the modeled axioms hold.** The bibliographic string is not identical, and the subject text says the axioms of the modeled edition hold for every edition it allows. The only instance already written is Namespaces in XML 1.0, appendix D: the grammar is aligned with every XML 1.0 edition, so gufo-xmlns imports `https://hiltonroscoe.com/ns/gufo/xml#` (Fifth Edition, 26 November 2008). A recommendation to use the latest version is not this test. When T3 matches, continue at T5 with that ontology.

**T4. Citation.** Either no ontology exists and T1 did not match, or the subject names the document and has no construct that is the same idea as a class of that document. The second arm applies even when an ontology of the cited edition exists. Naming a standard is not, by itself, a construct of the same idea. The row is citation. An individual of `markup:ReferencedPublication`. No classes for that document are declared in the specification namespace. Do not import an ontology of a different edition under the cited document's name. `markup:amends` is only for a corrigendum or an erratum of the same publication. `sgml:amends` is a subproperty of `markup:amends`. Do not use either for a citation of a different standard. DSSSL uses `dsssl:cites` for that.

**T5. The subject has a construct that is the same idea as a class of the other ontology, and the editions match or T3 matched.** Different standards reach this test when the edition test did not fail. A named shared model already matched T1, so this test does not decide it. For any other document, choose one of the three construct rows. Before the axiom, write one sentence: either "no owner axiom is false of this class" or "this owner axiom is false: <the axiom>".

| Row | The sentence | Write | Gate check |
|---|---|---|---|
| Same construct | No owner axiom is false, and the dependent does not need a new class | `owl:imports` the owner and use its IRI. Add axioms only when they do not contradict the import | Import closure stays coherent |
| Narrowing, same kind | No owner axiom is false, and every instance of the new class is an instance of the owner class | `rdfs:subClassOf` or `owl:equivalentClass`, plus the extra axioms. Write the owner axioms that remain true | A catalog negative whose `cq:form` is `disjoint` or `inconsistency`: the feature the parent allows and the child forbids is asserted `owl:disjointWith`, or asserting it makes the reasoner fail |
| Related, different identity | The sentence names an owner axiom that is false of the new class | A new IRI in the specification namespace. `markup:alignsWith` in a separate alignment module. Not a subclass | A catalog negative whose `cq:form` is `disjoint` or `inconsistency` for the forbidden subclass. An ASK that is false only because the triple was not asserted does not pass |

If you cannot name a false owner axiom, the row is same construct or narrowing. Do not open a new class in order to avoid the import. An alignment module is the only module that states `markup:alignsWith`. It does not turn a T2 citation into an import: when T2 matched, the spine does not `owl:imports` the other ontology, and the alignment triple uses `markup:alignsWith` without that import.

## Pairs already decided

- **XML and SGML.** XML rejects constraints SGML imposes (omitted tags, the SGML declaration, CONCUR, rank). `xml1:Element` is not a subclass of `sgml:Element`. `xml1:Document` is not a subclass of `sgml:SGMLDocument`. The core does not import `https://hiltonroscoe.com/ns/gufo/sgml#`. The alignment module states `markup:alignsWith` from each XML class to the SGML class of the same idea. Element, attribute, document, parse, content model, entity, notation, declaration, document type, DTD, and conformance stay in the XML namespace and in the SGML namespace. An XML document is not an SGML document.
- **Namespaces and XML.** Appendix D says the grammar is aligned with every XML 1.0 edition. That is T3. The core imports `https://hiltonroscoe.com/ns/gufo/xml#`. `xmlns:NamespaceWellFormedDocument` and `xmlns:NamespaceWellFormedElement` are subkinds of the XML classes. `xmlns:NamespaceConstraint` is disjoint with `xml1:WellFormednessConstraint`. `xmlns:ExpandedName` is not a subclass of `xml1:ElementType`.
- **XPath 1.0 and XML, and XPath 1.0 and Namespaces.** T2, as written under that test. The core imports gUFO and markup only. Expanded names are a new IRI. The existing file uses `xpath:modeledBy` on a class, pointing at `https://hiltonroscoe.com/ns/gufo/xmlns#`, because the cited Namespaces recommendation is 14 January 1999 and gUFO-XMLNS models the Third Edition of 8 December 2009. A new citation record does not copy `xpath:modeledBy`. The data model is owned by this ontology. It is not XDM.
- **HyTime and SGML.** HyTime (ISO/IEC 10744:1997) is an SGML application. Import `https://hiltonroscoe.com/ns/gufo/sgml#normative-social`. `hytime:HyTimeDocument` is a subclass of `sgml:DocumentInstance`. `hytime:ElementForm` is a `gufo:Type` that categorizes `sgml:ElementType`. Hyperlink forms are not `sgml:LinkProcess`. The grove repository exists, so the grove is the shared-model row: `owl:imports` `https://hiltonroscoe.com/ns/gufo/grove#`. Do not re-axiomatize grove classes in the HyTime namespace. `sgml:GrovePlan` is only the Cor.2 K.2.5.2 DTD-properties tree.
- **DSSSL, SGML, and HyTime.** DSSSL processes an SGML document and imports `https://hiltonroscoe.com/ns/gufo/sgml#normative-social` for that document. It cites the 1986 text. HyTime is T2, 1992 cited and 1997 modeled, not an import. `dsssl:FlowObject` is disjoint with `sgml:Element`. The grove is the same shared model: `owl:imports` `https://hiltonroscoe.com/ns/gufo/grove#`. Do not re-axiomatize grove classes in the DSSSL namespace.
- **XSLT and a query.** Run this procedure. Do not stop at "a stylesheet is an XML document." The inputs and outputs are the XDM owner. That repository does not exist, so those leaves are `recorded` and the module does not `owl:imports` `https://hiltonroscoe.com/ns/gufo/xdm#`. Do not declare XDM classes in the language namespace. A template, a function declaration, and a query are classes in the language namespace. Each is related to the XML element that spells it by `markup:alignsWith`. None of them is a subclass of `xml1:Element`. An XDM node is not a subclass of `xml1:Element` and not a subclass of `xpath:ElementNode`.
- **A corrigendum of the subject spec.** Same ontology, new coverage leaves, a corrigendum individual that `markup:amends` the standard individual. A new edition that falsifies existing axioms is a new ontology version.

## XQuery 3.1 decision trace

Apply the procedure to XQuery 3.1, W3C Recommendation 21 March 2017, `https://www.w3.org/TR/2017/REC-xquery-31-20170321/`. Two agents given this skill and that recommendation set produce this list and no other. This trace is the decision. It is not a second XQuery namespace and not a second data model.

The subject namespace is `https://hiltonroscoe.com/ns/gufo/xquery#`. Prefix `xquery`. The language is a subclass of `markup:FormalLanguage`. The recommendation is a subclass of `markup:Recommendation`.

### Spine imports

The spine `owl:imports` these IRIs, in this order, and no others:

1. `http://purl.org/nemo/gufo#`
2. `https://hiltonroscoe.com/ns/gufo/markup#`

XDM, the function library, and serialization have no repository. The spine does not `owl:imports` those IRIs. XDM is the example: the leaves are `recorded`, the rationale names `https://hiltonroscoe.com/ns/gufo/xdm#`, and the module does not declare node, item, sequence, or atomic-value classes in the XQuery namespace. The function library and serialization follow that example. Do not import `https://hiltonroscoe.com/ns/gufo/xml#`, `https://hiltonroscoe.com/ns/gufo/xmlns#`, `https://hiltonroscoe.com/ns/gufo/xpath10#`, `https://hiltonroscoe.com/ns/gufo/sgml#`, a schema ontology, or an XPath 3.1 ontology.

### Rows

| Document | Cited edition | Ontology and modeled edition | Test and row |
|---|---|---|---|
| XDM 3.1, 21 March 2017 | the recommendation of that date | no repository; owner `https://hiltonroscoe.com/ns/gufo/xdm#` | T1, no repository. Record the leaves. The rationale names that IRI. Do not `owl:imports` it. Do not declare node, item, sequence, or atomic-value classes in the XQuery namespace. Do not assert individuals of those classes |
| Functions and Operators 3.1, 21 March 2017 | the recommendation of that date | no repository; owner `https://hiltonroscoe.com/ns/gufo/xpath-functions#` | T1, no repository, the XDM example. Record the leaves. Do not `owl:imports` that IRI. Built-in functions stay with that owner |
| Serialization 3.1, 21 March 2017 | the recommendation of that date | no repository; owner `https://hiltonroscoe.com/ns/gufo/serialization#` | T1, no repository, the XDM example. Record the leaves. Do not `owl:imports` that IRI. Serialization parameters stay with that owner |
| XML 1.0 and XML 1.1 | E.1: XML 1.0 no earlier than the Third Edition, edition implementation-defined, or XML 1.1. A.2: the pair with Namespaces is implementation-defined | `https://hiltonroscoe.com/ns/gufo/xml#` models XML 1.0 Fifth Edition, 26 November 2008 | T2. Citation in the citation-record module. `cit:citedEdition` is "XML 1.0 no earlier than the Third Edition, edition implementation-defined, or XML 1.1". `cit:modeledBy` points at `https://hiltonroscoe.com/ns/gufo/xml#`, which has `cit:modeledEdition` "XML 1.0 Fifth Edition, 26 November 2008". That module imports `https://hiltonroscoe.com/ns/gufo/citation#`. The spine does not. Not an import of the XML ontology. Not a subclass. T3 does not apply: the recommendation does not say Fifth Edition axioms hold for XML 1.1 |
| Namespaces | E.1: the undated Namespaces in XML recommendation, or Namespaces in XML 1.1. A.2 makes the pair implementation-defined | `https://hiltonroscoe.com/ns/gufo/xmlns#` models Namespaces in XML 1.0 Third Edition, 8 December 2009 | T2. Citation in the citation-record module. `cit:citedEdition` is "Namespaces in XML, or Namespaces in XML 1.1; the pair with XML 1.0 or XML 1.1 is implementation-defined". `cit:modeledBy` points at `https://hiltonroscoe.com/ns/gufo/xmlns#`, which has `cit:modeledEdition` "Namespaces in XML 1.0 Third Edition, 8 December 2009". That module imports `https://hiltonroscoe.com/ns/gufo/citation#`. The spine does not. Not an import of the Namespaces ontology. Not a subclass |
| XPath 3.1, 21 March 2017 | introduction: XQuery 3.1 is an extension of XPath 3.1. E.2 dates that recommendation 21 March 2017 | no ontology models XPath 3.1 | T4. Citation. Not T1. Do not open `https://hiltonroscoe.com/ns/gufo/xpath31#` as an import of this list |
| XPath 1.0, 16 November 1999 | E.2, non-normative. The incorporated XPath is 3.1. Compatibility mode is false | `https://hiltonroscoe.com/ns/gufo/xpath10#` models the 1999 edition, not XPath 3.1 | T2. Citation in the citation-record module. `cit:citedEdition` is "XPath 3.1, 21 March 2017". `cit:modeledBy` points at `https://hiltonroscoe.com/ns/gufo/xpath10#`, which has `cit:modeledEdition` "XPath 1.0, 16 November 1999". That module imports `https://hiltonroscoe.com/ns/gufo/citation#`. The spine does not. Not an import of the XPath 1.0 ontology |
| XML Schema 1.0 Second Edition, 28 October 2004, or XML Schema 1.1, 5 April 2012 | implementation-defined which one; XDM augments the built-in types | no schema ontology in the family | T4. Citation of both editions. Do not declare schema types in the XQuery namespace |
| XQuery 1.0 and XPath 2.0 Formal Semantics, 14 December 2010 | E.2, non-normative. In 3.1 the inference rules are implementation-dependent | none | T4. Citation. Do not axiomatize the inference rules |
| XML Infoset, Second Edition, 4 February 2004 | non-normative processing step; construction of XDM is the XDM owner's | none owned here | T4. Citation |
| XQueryX 3.1, 21 March 2017 | E.2. Section 1: XQuery has this XML syntax | the element that spells a query is `xml1:Element` | T2 for the XML ontology, then the alignment row below. XQueryX is not a second language namespace |

### Alignment, and the subclass ban

`xquery:Query` and `xquery:FunctionDeclaration` are classes in `https://hiltonroscoe.com/ns/gufo/xquery#`. Each uses `markup:alignsWith` with object `xml1:Element`, the element that spells it. An XSLT template class uses the same property with the same object. The XQuery spine does not import an XSLT ontology; the template row is the row an XSLT ontology writes. None of these classes is `rdfs:subClassOf xml1:Element`.

No XDM node is `rdfs:subClassOf xml1:Element`. No XDM node is `rdfs:subClassOf xpath:ElementNode`. Do not subclass `xpath:Node`, `xpath:NodeSet`, or `xpath:ElementNode`. A direct element constructor builds an XDM node. That node is the XDM owner's class. The XQuery module does not declare it while `https://hiltonroscoe.com/ns/gufo/xdm#` has no repository. It is not `xml1:Element`.

## Build

Reuse the gufo-harness gate: OWL 2 DL profile, HermiT consistency and coherence (no unsatisfiable named class), gUFO SHACL, the competency catalog, and a coverage entry for every leaf. The catalog is the Turtle file. Each question is `https://hiltonroscoe.com/ns/gufo/cq#Question` with `cq:form` `entailment`, `inconsistency`, or `disjoint`. A negative entailment, including an expected count of 0, fails. A negative is an inconsistency probe or an asserted `owl:disjointWith`. Add SHACL when the constraint is an order or a tree that OWL 2 DL cannot state. If neither OWL nor SHACL can state it, record that with a rationale that names the expressivity limit. A requirement sentence is not closed by a boilerplate rationale. Do not encode it as a comment and call the clause covered. A before/after sentence, or a sentence that enables an event only in some states, is not a new class. Read `skills/eventb-spec-reading/SKILL.md`.

Coverage status is one of `encoded` (a `clauseNumber` annotation on the term), `term-encoded`, `shacl-encoded`, `regex-encoded`, `recorded` plus a rationale, or `not-applicable` for a numeric limit. A production that sits on a non-leaf parent still needs an encoded term or its own leaf. A generic "recorded elsewhere" rationale on a normative production is not coverage.

Phases, in order:

1. **Smoke.** The gate is green on an ontology that imports gUFO and the prerequisites chosen above.
2. **Spine.** One gUFO category per top concept. Settle type/token before axioms. Use a powertype where a schema declares types and instances hold tokens: `gufo:categorizes`, OWL punning, both facets asserted on each specific type (HermiT does not infer one facet from the other). Use a class enumeration for a closed keyword set. Element, attribute, document, and parse are classes of this specification even when another specification has a class of the same name.
3. **Clause modules.** One module per phase in the clause map. Each module imports what it uses. Each module has a small example A-box that makes its questions non-vacuous, including one negative whose `cq:form` is `inconsistency` or `disjoint`. Re-extract the pinned edition when the clause map gains a leaf, and commit the matching manifest and provisions table.
4. **Integration.** Reason over the full import closure, prerequisites included. Run the gate check in the reference table for every decision. Publication check: no verbatim spec text in the committed files.

Give the spec its own namespace and prefix. Modules of that spec import one another. Do not add another spec's classes to `https://hiltonroscoe.com/ns/gufo/sgml#`.

Stereotype each class by `gufo-harness/docs/gufo-use-rules.md`.

## Lock each reference with two questions

For every row you chose:

- Positive: the individual is inferred to have the type you intended.
- Negative: a constraint the later spec rejects is not inferred.

If the negative question fails, the relation is wrong. Change the row. Do not delete an axiom from the prerequisite ontology to force a subclass through. Do not move element, attribute, document, or parse into gufo-markup.

## Stop and ask

Stop before axiomatizing when:

- A parent axiom may be false in the new spec and the chosen row is import, subclass, or alignment.
- A named shared model is about to be re-axiomatized in the specification namespace. Grove is imported from `https://hiltonroscoe.com/ns/gufo/grove#`. XDM, the function library, and serialization are recorded while they have no repository.
- The only way to finish a clause is to paste specification text.
- A normative production would be closed by a boilerplate "recorded" rationale.

## Rationalizations

| Excuse | What to do |
|---|---|
| "XML is SGML, so subclass the SGML element" | XML rejects SGML constraints. `markup:alignsWith`. The classes stay in each specification ontology |
| "Importing all of SGML is the reference" | Import is for constructs whose axioms still hold. A citation or an alignment module is the other case |
| "The cited edition is close enough to import" | T2. Citation, both edition strings, no import of the other ontology, no subclass. The individuals follow the DSSSL shape. The predicates are the citation IRIs |
| "XQuery cites XML, so import XML and subclass Element" | The XQuery 3.1 trace is the list. Citation of XML and Namespaces. `markup:alignsWith` for the element that spells the query. No subclass of `xml1:Element` or `xpath:ElementNode` |
| "XPath 1.0 is the XPath that XQuery uses" | XQuery 3.1 extends XPath 3.1. Do not import `https://hiltonroscoe.com/ns/gufo/xpath10#` |
| "I'll declare alignsWith locally until markup has it" | One IRI, declared in gufo-markup. Do not declare a second one |
| "The clause is recorded, so the phase is done" | A normative production needs an encoded term or a rationale that names the expressivity limit |
| "HyTime links are clause 12 links" | HyTime links are architectural forms over SGML element types |
| "The XSLT template is the XML element" | The element is the syntax token. The template is the XSLT construct. `markup:alignsWith` |
| "I'll deepen SGML until HyTime is easy" | Import the SGML module HyTime already imports. Architectural forms and the grove stay out of the SGML ontology. Cor.2 notation attribute lists are already encoded there |
| "The grove ontology is missing, so record the leaves and do not import it" | The repository exists. Import `https://hiltonroscoe.com/ns/gufo/grove#`. Do not re-axiomatize grove classes in the specification namespace. XDM still has no repository: record those leaves and do not import `https://hiltonroscoe.com/ns/gufo/xdm#` |
