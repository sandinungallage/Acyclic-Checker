import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Deque;
import java.util.List;

/**
 * Student ID : 20240118
 * IIT ID     : w2152942
 * Name       : Sandinu Nethmika
 * Module     : 5SENG003W Algorithms (2025/26)
 */
public class AcyclicityChecker {

    private static final int WHITE = 0;
    private static final int GRAY = 1;
    private static final int BLACK = 2;

    private final DirectedGraph graph;

    /**
     * Creates a checker for the given graph.
     *
     * @param graph the directed graph to analyse
     */
    public AcyclicityChecker(DirectedGraph graph) {
        this.graph = graph;
    }



    public boolean checkAcyclic() {
        int n = graph.vertexCount();

        // Copy out-degrees into a working array.
        // The original graph object is never modified.
        int[] outDeg = new int[n];
        for (int v = 0; v < n; v++) {
            outDeg[v] = graph.outdegree(v);
        }

        // Enqueue every vertex that is already a sink.
        Deque<Integer> queue = new ArrayDeque<>();
        for (int v = 0; v < n; v++) {
            if (outDeg[v] == 0) {
                queue.addLast(v);
            }
        }

        System.out.println("=== Sink Elimination ===");
        System.out.println("Vertices : " + n
                + "   Edges : " + graph.edgeCount());
        System.out.println();

        List<Integer> removalOrder = new ArrayList<>();

        while (!queue.isEmpty()) {
            int sink = queue.removeFirst();
            removalOrder.add(sink);
            System.out.println("Remove sink " + sink
                    + "   (vertices remaining: "
                    + (n - removalOrder.size()) + ")");

            // Decrement working out-degree of each predecessor.
            for (int pred : graph.incomingOf(sink)) {
                outDeg[pred]--;
                if (outDeg[pred] == 0) {
                    queue.addLast(pred);
                }
            }
        }

        System.out.println();

        if (removalOrder.size() == n) {
            System.out.println("All vertices removed — graph is acyclic.");
            System.out.println("Removal order : " + removalOrder);
            System.out.println();
            return true;
        }

        // Collect vertices that were never removed.
        boolean[] removed = new boolean[n];
        for (int v : removalOrder) {
            removed[v] = true;
        }
        List<Integer> remaining = new ArrayList<>();
        for (int v = 0; v < n; v++) {
            if (!removed[v]) {
                remaining.add(v);
            }
        }

        System.out.println("No sink in remaining subgraph — cycle detected.");
        System.out.println("Remaining vertices : " + remaining);
        System.out.println();
        return false;
    }

    public List<Integer> findCycle() {
        int n = graph.vertexCount();
        int[] colour = new int[n]; // all WHITE by default
        int[] parent = new int[n];
        Arrays.fill(parent, -1);

        for (int v = 0; v < n; v++) {
            if (colour[v] == WHITE) {
                List<Integer> cycle = dfs(v, colour, parent);
                if (!cycle.isEmpty()) {
                    return cycle;
                }
            }
        }
        return Collections.emptyList();
    }

    /**
     * Recursive DFS helper. Colours {@code v} GRAY on entry and BLACK
     * on exit. A GRAY neighbour signals a back edge and a cycle.
     *
     * @param v      current vertex
     * @param colour colour array shared across recursion
     * @param parent DFS parent array for cycle reconstruction
     * @return cycle list if found, empty otherwise
     */
    private List<Integer> dfs(int v, int[] colour, int[] parent) {
        colour[v] = GRAY;

        for (int nb : graph.outgoingOf(v)) {
            if (colour[nb] == GRAY) {
                // Back edge v -> nb: reconstruct the cycle.
                return buildCycle(nb, v, parent);
            }
            if (colour[nb] == WHITE) {
                parent[nb] = v;
                List<Integer> cycle = dfs(nb, colour, parent);
                if (!cycle.isEmpty()) {
                    return cycle;
                }
            }
        }

        colour[v] = BLACK;
        return Collections.emptyList();
    }

    /**
     * Reconstructs the cycle by following parent pointers from
     * {@code end} back to {@code start}.
     *
     * @param start  the GRAY vertex reached by the back edge
     * @param end    the vertex that discovered the back edge
     * @param parent DFS parent array
     * @return ordered list [start, ..., end, start]
     */
    private List<Integer> buildCycle(int start, int end, int[] parent) {
        List<Integer> cycle = new ArrayList<>();
        int cur = end;
        while (cur != start) {
            cycle.add(cur);
            cur = parent[cur];
        }
        cycle.add(start);
        Collections.reverse(cycle);
        cycle.add(start); // close the cycle
        return cycle;
    }
}