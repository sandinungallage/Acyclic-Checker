import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Student ID : 20240118
 * IIT ID     : w2152942
 * Name       : Sandinu Nethmika
 * Module     : 5SENG003W Algorithms (2025/26)
 */

public class DirectedGraph {

    private final int vertexCount;
    private final List<List<Integer>> outgoing;
    private final List<List<Integer>> incoming;
    private final int[] outdegree;
    private int edgeCount;

    /**
     * Creates a graph with {@code vertexCount} vertices and no edges.
     * Vertices are numbered 0 to vertexCount - 1.
     *
     * @param vertexCount number of vertices (must be non-negative)
     */
    public DirectedGraph(int vertexCount) {
        if (vertexCount < 0) {
            throw new IllegalArgumentException(
                    "Vertex count must be non-negative.");
        }
        this.vertexCount = vertexCount;
        this.outgoing = new ArrayList<>(vertexCount);
        this.incoming = new ArrayList<>(vertexCount);
        this.outdegree = new int[vertexCount];
        this.edgeCount = 0;

        for (int v = 0; v < vertexCount; v++) {
            outgoing.add(new ArrayList<>());
            incoming.add(new ArrayList<>());
        }
    }

    /**
     * Adds a directed edge from {@code from} to {@code to}.
     *
     * @param from source vertex
     * @param to   destination vertex
     */
    public void addEdge(int from, int to) {
        validateVertex(from);
        validateVertex(to);
        outgoing.get(from).add(to);
        incoming.get(to).add(from);
        outdegree[from]++;
        edgeCount++;
    }

    /**
     * Returns the total number of vertices in the graph.
     *
     * @return vertex count
     */
    public int vertexCount() {
        return vertexCount;
    }

    /**
     * Returns the total number of edges in the graph.
     *
     * @return edge count
     */
    public int edgeCount() {
        return edgeCount;
    }

    /**
     * Returns the out-degree of vertex {@code v}.
     *
     * @param v a vertex
     * @return out-degree of v
     */
    public int outdegree(int v) {
        validateVertex(v);
        return outdegree[v];
    }

    /**
     * Returns an unmodifiable view of the outgoing neighbours of {@code v}.
     *
     * @param v a vertex
     * @return list of vertices that v points to
     */
    public List<Integer> outgoingOf(int v) {
        validateVertex(v);
        return Collections.unmodifiableList(outgoing.get(v));
    }

    /**
     * Returns an unmodifiable view of the incoming neighbours of {@code v}.
     *
     * @param v a vertex
     * @return list of vertices that point to v
     */
    public List<Integer> incomingOf(int v) {
        validateVertex(v);
        return Collections.unmodifiableList(incoming.get(v));
    }

    /*---------------------------------------------------------
     *  Helper
     *---------------------------------------------------------*/

    private void validateVertex(int v) {
        if (v < 0 || v >= vertexCount) {
            throw new IllegalArgumentException("Vertex out of range: " + v);
        }
    }
}