/**
 * Checker.java
 *
 * Sink elimination (Kahn's algorithm idea):
 *   1. Seed a queue with all initial sinks (outDegree == 0)
 *   2. Pop a sink, record it, walk its predecessors in one pass —
 *      decrement outDegree and enqueue any that hit 0
 *   3. If queue empties while nodes remain → cyclic
 *
 * KEY: timing wraps ONLY the computation loop, not the I/O.
 * Steps are stored in int[] and printed after the timer stops,
 * so the reported time reflects true algorithm cost (not println overhead).
 */

import java.util.ArrayDeque;
import java.util.Arrays;

public class Checker {

    public static void check(Graph g) {
        int   totalNodes  = g.orderCount();
        int[] nodeOrder   = g.nodeOrder();

        // header output (not timed)
        System.out.println("Graph has " + g.getNodeCount()
            + " nodes (also known as vertices) and "
            + g.getEdgeCount() + " edges.");

        StringBuilder sb = new StringBuilder("[");
        for (int i = 0; i < totalNodes; i++) {
            if (i > 0) sb.append(", ");
            sb.append(nodeOrder[i]);
        }
        sb.append("]");
        System.out.println("Nodes found: " + sb);
        System.out.println();
        System.out.println("Running sink elimination algorithm...");

        // Store removed sinks — printed after timer ends
        int[] removalOrder = new int[totalNodes];
        int   removedCount = 0;
        int[] cycle        = null;

        long startTime = System.nanoTime();

        boolean[] queued = new boolean[g.nodeCount];
        ArrayDeque<Integer> queue = new ArrayDeque<>();

        for (int i = 0; i < totalNodes; i++) {
            int v = nodeOrder[i];
            if (g.outDegree[v] == 0) { queue.add(v); queued[v] = true; }
        }

        while (g.activeNodes > 0) {
            if (queue.isEmpty()) {
                cycle = extractCycle(g);
                break;
            }

            int sink = queue.poll();
            removalOrder[removedCount++] = sink;

            // single pass over predecessors: decrement outDegree + check for new sinks
            for (int predecessor : g.inEdges[sink]) {
                if (g.active[predecessor]) {
                    if (--g.outDegree[predecessor] == 0 && !queued[predecessor]) {
                        queue.add(predecessor);
                        queued[predecessor] = true;
                    }
                }
            }
            g.active[sink] = false;
            g.activeNodes--;
        }

        long endTime = System.nanoTime();

        // step-by-step output (not timed)
        for (int i = 0; i < removedCount; i++) {
            System.out.println("Step " + (i + 1) + ":  Node " + removalOrder[i]
                + " is a sink (no outgoing edges). Removing it. "
                + (totalNodes - i - 1) + " nodes remaining.");
        }

        if (cycle != null) {
            System.out.println("No more sinks found. "
                + (totalNodes - removedCount) + " nodes remain in the graph.");
            System.out.println();
            System.out.println("The graph is cyclic.");

            StringBuilder cycleLine = new StringBuilder("Cycle found: ");
            for (int i = 0; i < cycle.length; i++) {
                if (i > 0) cycleLine.append(" -> ");
                cycleLine.append(cycle[i]);
            }
            System.out.println(cycleLine);
        } else {
            System.out.println();
            System.out.println("All " + g.getNodeCount()
                + " nodes were removed as sinks.");
            System.out.println("The graph is acyclic.");
        }

        System.out.println();
        System.out.printf("Time taken: %.3f ms%n", (endTime - startTime) / 1_000_000.0);
    }

    /**
     * Follows edges from the lowest-numbered active node until a revisit.
     * Since no sinks remain, every active node has a successor — cycle guaranteed.
     */
    private static int[] extractCycle(Graph g) {
        int startNode = -1;
        for (int v = 0; v < g.nodeCount; v++) {
            if (g.active[v]) { startNode = v; break; }
        }

        int[] visitStep = new int[g.nodeCount];
        Arrays.fill(visitStep, -1);
        int[] path       = new int[g.nodeCount];
        int   pathLength = 0;
        int   current    = startNode;

        while (visitStep[current] == -1) {
            visitStep[current] = pathLength;
            path[pathLength++]  = current;
            current             = g.getFirstSuccessor(current);
        }

        int cycleStart = visitStep[current];
        int[] cycle    = new int[pathLength - cycleStart + 1];
        for (int i = cycleStart; i < pathLength; i++) cycle[i - cycleStart] = path[i];
        cycle[pathLength - cycleStart] = current;
        return cycle;
    }
}
