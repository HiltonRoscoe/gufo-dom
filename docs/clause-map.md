# DOM Standard, clause map

Edition: DOM Standard Review Draft, published 15 June 2020, also the W3C Recommendation snapshot. Address: https://dom.spec.whatwg.org/review-drafts/2020-06/. Document revision `118f0055ba76860de5ce1acd04d3a69093a67523`. Pinned file: `references/dom-review-draft-2020-06-15.html`. No erratum is incorporated. The publication individual is `dom:june2020ReviewDraft`, a `markup:Recommendation`.

These rows are fixed before the axioms in `ontology/model.ttl`.

## Incorporated documents

| Document | Cited edition | Row | Import |
|---|---|---|---|
| XML 1.0 | Extensible Markup Language (XML) 1.0 (Fifth Edition), 26 November 2008 | T5. Modeled edition "XML 1.0 (Fifth Edition, 26 November 2008)". False of a DOM document: exactly one document element, exactly one document type, and XML well-formedness. False of a DOM element: exactly one element type. False of a DOM attribute: an XML attribute is not a node. | No. `markup:alignsWith` only. |
| Namespaces in XML | Namespaces in XML 1.0 (Third Edition), 8 December 2009 | Same edition as the xmlns ontology. T5 does not import. A namespace-well-formed element is an XML element, and that axiom is already false here. | No. The check is `dom:QualifiedNameValidation`. |
| XPath 1.0 | XML Path Language (XPath) Version 1.0, 16 November 1999 | Informative. Modeled edition "XPath 1.0, W3C Recommendation 16 November 1999". T4: the host interfaces are incomplete and the W3C status marks them non-normative. False of a DOM node: an XPath tree node comes from a namespace-conformant XML source and is not a live HTML node. | No. Alignment only. No expression class. |
| HTML Standard | HTML Standard, Living Standard (undated) | T2 does not match "latest". `gufo-html` is a wave-10 sibling and is not on main. | No. Citation only. No Window class. |
| Selectors Level 4 | Selectors Level 4 (undated draft) | `gufo-selectors` is a wave-10 sibling and is not on main. | No. Citation only. No selector class. |
| Infra, Web IDL, URL, Encoding, UI Events, ECMAScript, High Resolution Time, Console, DeviceOrientation, Service Workers, Touch Events | Undated living standards or drafts, as the bibliography writes them | T4. No ontology in this family. | No. Their classes are not declared. |
| DOM Level 3 Core | 7 April 2004, informative | T4. No ontology. Section 9 removes interfaces. They are not redeclared. | No. |
| DOM Level 3 XPath | NOTE dated 3 November 2020 in this bibliography | The family Candidate Recommendation of 31 March 2003 is a different document. | No. |
| DOM Level 3 Events | NOTE of 7 November 2003, informative | Mutation events are removed by section 9. | No. |
| DOM Parsing and Serialization | Undated GitHub draft | The family Candidate Recommendation of 17 June 2014 is a different document. | No. |
| Element Traversal bibliography key | The entry's URL is the DOM living standard | Not a separate recommendation. | No. |
| CSSOM View, Fullscreen, Indexed Database API, Selectors API Level 2 | Informative, undated | No ontology. | No. |

The review draft does not cite the XML Information Set. The family queue edge to `gufo-infoset` is not an `owl:imports`. An information item is an abstract description of an XML document. That axiom is false of a live DOM node, which may be HTML. Alignment only. No infoset class is declared. No cited-edition string is invented for a document this draft does not name.

Grove is not named. There is no grove alignment and no grove import. XDM, the XPath function library, and serialization are not cited and are not T1. They are not imported.

Family members not incorporated by this review draft, and not extracted: DOM Level 1, the DOM Level 2 suite, DOM Level 3 Load and Save, and DOM Level 3 Validation. DOM Level 2 Traversal and Range are named in the goals as historical input. The goals link is mis-anchored and the bibliography has no separate dated entry for them. They are not pinned.

## Modules

| Module | IRI | Imports |
|---|---|---|
| Spine | `https://hiltonroscoe.com/ns/gufo/dom#` | gUFO and markup only. No domain class. |
| Model | `https://hiltonroscoe.com/ns/gufo/dom#model` | The spine. |
| Examples | `https://hiltonroscoe.com/ns/gufo/dom#model-abox` | The model. |
| Alignment | `https://hiltonroscoe.com/ns/gufo/dom#alignment` | The spine. `markup:alignsWith` only. |
| Citations | `https://hiltonroscoe.com/ns/gufo/dom#references` | Citation vocabulary, markup, and the spine. Not in the reasoned graph. |

Phase P1 is the only phase. It is this edition.

## Leaves

A leaf is a section with its own statement. Empty containers are not leaves: `title`, `events`, `nodes`, `ranges`, `index`, `references`. Every other section id in `ontology/extracted-manifest.txt` is a leaf. Encoded leaves name a class in `ontology/coverage.ttl`. Recorded leaves name the expressivity limit or the missing owner. Web IDL mixins are recorded: a mixin is not an OWL class that preserves the host stereotype. Removed DOM Level 3 interfaces are recorded and are not declared.
