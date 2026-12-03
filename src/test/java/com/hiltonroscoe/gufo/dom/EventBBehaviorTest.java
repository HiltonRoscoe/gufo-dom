package com.hiltonroscoe.gufo.dom;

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
import static org.junit.jupiter.api.Assertions.assertTrue;

/**
 * Camille developments for signal abort, dispatch, construction, the path
 * walks, the abort-algorithm collection, firing's copied return, listener
 * observation, pre-insert, slot assignment, and dictionary conversion.
 * Qualified-name validation stays recorded.
 */
class EventBBehaviorTest {

    private static final Path ROOT = Path.of(System.getProperty("project.root", ".")).toAbsolutePath();
    private static final String VOCABULARY = "https://hiltonroscoe.com/ns/gufo/eventb-coverage#";
    private static final Pattern ROW = Pattern.compile(
            "(?m)^(dom:EventB-[A-Za-z0-9_-]+ a ebcov:EventBCoverage ;.*?)(?=^dom:EventB-|\\z)",
            Pattern.DOTALL);

    @Test
    void developmentsMatchTheRegistry() throws Exception {
        String registry = Files.readString(ROOT.resolve("eventb/behavior-coverage.ttl"), StandardCharsets.UTF_8);
        assertTrue(registry.contains("owl:imports <" + VOCABULARY + ">"));
        assertTrue(registry.contains("not-imported https://hiltonroscoe.com/ns/gufo/xml#"));
        assertTrue(registry.contains("returnedValue ≔ dispatchResult"));
        assertTrue(registry.contains("pendingBubble=empty"));
        assertTrue(registry.contains("nonPassive=empty"));
        assertTrue(registry.contains("countOk(pairOf(nodeKind↦parentKind)↦elementChildren(parent↦mark))=TRUE"));
        assertTrue(registry.contains("slotMap ≔ place(slotMap↦pairOf(slottable↦slot))"));
        assertTrue(registry.contains("attributes ≔ write(attributes↦pairOf(member↦lookup(dictionary↦member)))"));
        assertFalse(registry.contains("parent∈Document∨parent∈Element"));
        assertFalse(registry.contains("phase ≔ fired"), "firing chooses a boolean phase");
        assertFalse(registry.contains("∀n·n∈Slotable⇒assigned(n)"));

        assertEquals(
                List.of("phase=pending", "signal∈Signal"),
                guards(ROOT.resolve("eventb/signal-abort/SignalAbort.camille")));
        assertEquals(List.of("phase ≔ aborted"), actions(ROOT.resolve("eventb/signal-abort/SignalAbort.camille")));
        assertEquals(
                List.of(
                        "phase=pending",
                        "eventObject∈Event",
                        "target∈Target",
                        "canceled∈BOOL",
                        "canceled=FALSE"),
                guards(ROOT.resolve("eventb/dispatch-returned-true/DispatchReturnTrue.camille")));
        assertEquals(
                List.of("phase ≔ returnedTrue"),
                actions(ROOT.resolve("eventb/dispatch-returned-true/DispatchReturnTrue.camille")));
        assertEquals(
                List.of(
                        "phase=pending",
                        "eventObject∈Event",
                        "target∈Target",
                        "canceled∈BOOL",
                        "canceled=TRUE"),
                guards(ROOT.resolve("eventb/dispatch-returned-false/DispatchReturnFalse.camille")));
        assertEquals(
                List.of("phase ≔ returnedFalse"),
                actions(ROOT.resolve("eventb/dispatch-returned-false/DispatchReturnFalse.camille")));

        Set<String> abort = check(registry, ROOT.resolve("eventb/signal-abort"), Set.of(
                "AbortSignaling.buc", "SignalAbort.bum", "SignalAbort_flag.bum"));
        assertTrue(abort.contains("dom:EventB-abort"));
        assertTrue(abort.contains("dom:EventB-qualified-name"));
        assertFalse(abort.contains("dom:EventB-slot-assignment"));
        assertFalse(abort.contains("dom:EventB-dispatch-true"));

        Set<String> algorithms = check(registry, ROOT.resolve("eventb/abort-algorithms"), Set.of(
                "AbortAlgorithms.buc", "RunAbortAlgorithms.bum", "RunAbortAlgorithms_flag.bum"));
        assertTrue(algorithms.contains("dom:EventB-abort-run"));
        assertTrue(algorithms.contains("dom:EventB-abort-algorithms"));
        assertFalse(algorithms.contains("dom:EventB-abort"));

        Set<String> returnedTrue = check(registry, ROOT.resolve("eventb/dispatch-returned-true"), Set.of(
                "DispatchAccepted.buc", "DispatchReturnTrue.bum", "DispatchReturnTrue_flag.bum"));
        assertTrue(returnedTrue.contains("dom:EventB-dispatch-true"));
        assertTrue(returnedTrue.contains("dom:EventB-qualified-name"));
        assertFalse(returnedTrue.contains("dom:EventB-dispatch-false"));

        Set<String> path = check(registry, ROOT.resolve("eventb/dispatch-path"), Set.of(
                "DispatchPath.buc", "WalkPath.bum", "WalkPath_flag.bum"));
        assertTrue(path.contains("dom:EventB-dispatch-capture"));
        assertTrue(path.contains("dom:EventB-dispatch-bubble"));
        assertTrue(path.contains("dom:EventB-dispatch-skip"));
        assertTrue(path.contains("dom:EventB-dispatch-path"));
        assertFalse(path.contains("dom:EventB-dispatch-true"));

        Set<String> returnedFalse = check(registry, ROOT.resolve("eventb/dispatch-returned-false"), Set.of(
                "DispatchCanceled.buc", "DispatchReturnFalse.bum", "DispatchReturnFalse_flag.bum"));
        assertTrue(returnedFalse.contains("dom:EventB-dispatch-false"));
        assertFalse(returnedFalse.contains("dom:EventB-dispatch-true"));

        Set<String> construction = check(registry, ROOT.resolve("eventb/event-construction"), Set.of(
                "EventConstruction.buc", "ConstructEvent.bum", "ConstructEvent_flag.bum"));
        assertTrue(construction.contains("dom:EventB-construct"));
        assertFalse(construction.contains("dom:EventB-construct-dictionary"));

        Set<String> firing = check(registry, ROOT.resolve("eventb/firing-return"), Set.of(
                "FiringReturn.buc", "FireEvent.bum", "FireEvent_flag.bum"));
        assertTrue(firing.contains("dom:EventB-firing-return"));
        assertFalse(firing.contains("dom:EventB-dispatch-true"));

        Set<String> listeners = check(registry, ROOT.resolve("eventb/listener-observation"), Set.of(
                "ListenerWatch.buc", "ObserveListeners.bum", "ObserveListeners_flag.bum"));
        assertTrue(listeners.contains("dom:EventB-listener-observation"));

        Set<String> insert = check(registry, ROOT.resolve("eventb/pre-insert"), Set.of(
                "PreInsert.buc", "InsertNode.bum", "InsertNode_flag.bum"));
        assertTrue(insert.contains("dom:EventB-mutation-validity"));
        assertTrue(insert.contains("dom:EventB-insert-order"));

        Set<String> slots = check(registry, ROOT.resolve("eventb/slot-assignment"), Set.of(
                "AssignSlots.buc", "AssignSlotables.bum", "AssignSlotables_flag.bum"));
        assertTrue(slots.contains("dom:EventB-slot-assignment"));
        assertTrue(slots.contains("dom:EventB-slot-assign-one"));
        assertTrue(slots.contains("dom:EventB-slot-order"));
        assertTrue(slots.contains("dom:EventB-qualified-name"));

        Set<String> dictionary = check(registry, ROOT.resolve("eventb/event-dictionary"), Set.of(
                "EventDictionary.buc", "ApplyDictionary.bum", "ApplyDictionary_flag.bum"));
        assertTrue(dictionary.contains("dom:EventB-construct-dictionary"));
        assertTrue(dictionary.contains("dom:EventB-dictionary-apply"));
        assertTrue(dictionary.contains("dom:EventB-dictionary-materialize"));
        assertFalse(dictionary.contains("dom:EventB-construct"));

        walkAbort();
        walkReturn(true);
        walkReturn(false);
        walkConstruction();
        assertReasonedModulesOmitTheVocabulary();
    }

    private static Set<String> check(String registry, Path source, Set<String> components) throws Exception {
        Path generated = Files.createTempDirectory("dom-eventb");
        CamilleToRodin.translate(source, generated);
        return EventBText.check(generated, rowsFor(registry, components), "dom:EventB-");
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

    private static void walkAbort() {
        State start = new State("pending", false);
        assertTrue(glue(start, "aborted"));
        assertTrue(enabled(start));
        State done = new State("aborted", true);
        assertTrue(glue(done, "aborted"));
        assertFalse(enabled(done));
    }

    private static void walkReturn(boolean canceled) {
        State start = new State("pending", false);
        String after = canceled ? "returnedFalse" : "returnedTrue";
        assertTrue(glue(start, after));
        assertEquals(!canceled, returnTrueEnabled(start, canceled));
        assertEquals(canceled, returnFalseEnabled(start, canceled));
        State done = new State(after, true);
        assertTrue(glue(done, after));
        assertFalse(returnTrueEnabled(done, canceled));
        assertFalse(returnFalseEnabled(done, canceled));
    }

    private static void walkConstruction() {
        State start = new State("pending", false);
        assertTrue(glue(start, "constructed"));
        assertTrue(enabled(start));
        State done = new State("constructed", true);
        assertTrue(glue(done, "constructed"));
        assertFalse(enabled(done));
    }

    private static boolean enabled(State state) {
        return state.phase.equals("pending");
    }

    private static boolean returnTrueEnabled(State state, boolean canceled) {
        return state.phase.equals("pending") && !canceled;
    }

    private static boolean returnFalseEnabled(State state, boolean canceled) {
        return state.phase.equals("pending") && canceled;
    }

    private static boolean glue(State state, String after) {
        return state.phase.equals(after) == state.flag;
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
