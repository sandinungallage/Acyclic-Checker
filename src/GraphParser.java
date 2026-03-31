import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Student ID : 20240118
 * IIT ID     : w2152942
 * Name       : Sandinu Nethmika
 * Module     : 5SENG003W Algorithms (2025/26)
 */

public class GraphParser {

    /**
     * Parses the file at {@code filename} and returns the graph it describes.
     *
     * @param filename path to the input file
     * @return fully populated DirectedGraph
     * @throws IOException if the file cannot be read or is malformed
     */
    public static DirectedGraph parse(String filename) throws IOException {
        List<int[]> edges = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filename))) {

            String firstLine = nextLine(br);
            if (firstLine == null) {
                throw new IOException("File is empty: " + filename);
            }

            String[] firstTokens = firstLine.split("\\s+");
            int declaredVertexCount = -1;

            if (firstTokens.length == 1) {
                // Format A: first line is the vertex count.
                try {
                    declaredVertexCount = Integer.parseInt(firstTokens[0]);
                } catch (NumberFormatException e) {
                    throw new IOException(
                            "First line must be a vertex count or an edge pair: "
                                    + firstLine);
                }
            } else if (firstTokens.length == 2) {
                // Format B: first line is already an edge pair.
                edges.add(parseEdge(firstTokens, firstLine));
            } else {
                throw new IOException(
                        "Each edge line must contain exactly two integers: "
                                + firstLine);
            }

            // Read all remaining edge lines.
            String line;
            while ((line = nextLine(br)) != null) {
                String[] tokens = line.split("\\s+");
                if (tokens.length != 2) {
                    throw new IOException(
                            "Each edge line must contain exactly two integers: "
                                    + line);
                }
                edges.add(parseEdge(tokens, line));
            }

            // Determine the final number of vertices.
            // Use the declared count if available; increase it if any edge
            // refers to a vertex index outside the declared range.
            int neededVertexCount = declaredVertexCount;
            for (int[] edge : edges) {
                int highest = Math.max(edge[0], edge[1]) + 1;
                if (highest > neededVertexCount) {
                    neededVertexCount = highest;
                }
            }

            if (neededVertexCount < 0) {
                neededVertexCount = 0;
            }

            // Build and return the graph.
            DirectedGraph graph = new DirectedGraph(neededVertexCount);
            for (int[] edge : edges) {
                graph.addEdge(edge[0], edge[1]);
            }
            return graph;
        }
    }

    /**
     * Parses one directed edge from exactly two tokens.
     *
     * @param tokens       exactly two tokenised integers
     * @param originalLine original text for error reporting
     * @return int array {from, to}
     * @throws IOException if tokens are not valid integers
     */
    private static int[] parseEdge(String[] tokens, String originalLine)
            throws IOException {
        try {
            int from = Integer.parseInt(tokens[0]);
            int to = Integer.parseInt(tokens[1]);
            return new int[] { from, to };
        } catch (NumberFormatException e) {
            throw new IOException(
                    "Edge tokens must be integers: " + originalLine);
        }
    }

    /**
     * Returns the next non-blank, non-comment line from the reader,
     * or {@code null} if the end of file is reached.
     *
     * @param br an open BufferedReader
     * @return next meaningful line or null
     * @throws IOException if reading fails
     */
    private static String nextLine(BufferedReader br) throws IOException {
        String line;
        while ((line = br.readLine()) != null) {
            line = line.trim();
            if (!line.isEmpty() && !line.startsWith("#")) {
                return line;
            }
        }
        return null;
    }
}