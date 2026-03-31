/**
 * Graph.java
 *
 * Directed graph using ArrayList adjacency lists.
 *
 * outEdges[v]   — successors of v (nodes v points to)
 * inEdges[v]    — predecessors of v (nodes pointing to v)
 * outDegree[v]  — active outgoing edge count; 0 means v is a sink
 * active[v]     — true while v is still in the graph
 */

import java.util.ArrayList;

public class Graph {

    final int nodeCount;
    final int[] outDegree;
    final boolean[] active;
    final ArrayList<Integer>[] outEdges;
    final ArrayList<Integer>[] inEdges;
    int activeNodes;
    int edgeCount;

    // nodes in the order they first appear in the input file
    private final int[] discoveryOrder;
    private int discoveryCount;

    @SuppressWarnings("unchecked")
    public Graph(int nodeCount) {
        this.nodeCount = nodeCount;
        outDegree     = new int[nodeCount];
        active        = new boolean[nodeCount];
        outEdges      = new ArrayList[nodeCount];
        inEdges       = new ArrayList[nodeCount];
        discoveryOrder = new int[nodeCount];
        for (int i = 0; i < nodeCount; i++) {
            outEdges[i] = new ArrayList<>();
            inEdges[i]  = new ArrayList<>();
        }
    }

    public void addEdge(int from, int to) {
        if (!active[from]) { active[from] = true; discoveryOrder[discoveryCount++] = from; activeNodes++; }
        if (!active[to])   { active[to]   = true; discoveryOrder[discoveryCount++] = to;   activeNodes++; }
        if (!outEdges[from].contains(to)) { // skip duplicate edges
            outEdges[from].add(to);
            inEdges[to].add(from);
            outDegree[from]++;
            edgeCount++;
        }
    }

    // Returns first active successor of v, or -1 if none (used by cycle finder)
    public int getFirstSuccessor(int v) {
        for (int successor : outEdges[v]) if (active[successor]) return successor;
        return -1;
    }

    public int   getNodeCount()      { return nodeCount; }
    public int   getEdgeCount()      { return edgeCount; }
    public int   orderCount()        { return discoveryCount; }
    public int[] nodeOrder()         { return discoveryOrder; }
    public boolean isEmpty()         { return activeNodes == 0; }
}
