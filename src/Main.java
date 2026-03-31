import java.io.IOException;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Entry point for the directed graph acyclicity checker.
 *
 * Compile : javac *.java
 * Run     : java Main <input-file>
 *
 * Student ID : 20240118
 * IIT ID     : w2152942
 * Name       : Sandinu Nethmika
 * Module     : 5SENG003W Algorithms (2025/26)
 */

public class Main {

    public static void main(String[] arguments) {

        if (arguments.length == 0) {
            displayUsage();
            return;
        }

        String inputFile = arguments[0];

        try {
            DirectedGraph dg = GraphParser.parse(inputFile);

            printGraphSummary(inputFile, dg);

            AcyclicityChecker acChecker = new AcyclicityChecker(dg);
            boolean isAcyclic = acChecker.checkAcyclic();

            if (isAcyclic) {
                System.out.println("ANSWER: yes  (the graph is acyclic)");
            } else {
                System.out.println("ANSWER: No   (the graph contains a cycle)");
                System.out.println();
                printCycle(acChecker);
            }

        } catch (IOException ex) {
            System.err.println("Error: " + ex.getMessage());
            System.exit(1);
        }
    }

    // Helper method for usage message
    private static void displayUsage() {
        System.out.println("Usage: java Main <input-file>");
        System.exit(1);
    }

    // Helper method to print graph details
    private static void printGraphSummary(String fileName, DirectedGraph graph) {
        System.out.println("File     : " + fileName);
        System.out.println("Vertices : " + graph.vertexCount());
        System.out.println("Edges    : " + graph.edgeCount());
        System.out.println();
    }

    // Helper method to print cycle details
    private static void printCycle(AcyclicityChecker checker) {
        System.out.println("=== Cycle Detection (DFS) ===");

        List<Integer> cycleList = checker.findCycle();

        if (cycleList == null || cycleList.isEmpty()) {
            System.out.println("No cycle returned by DFS.");
            return;
        }

        String cyclePath = cycleList.stream()
                .map(Object::toString)
                .collect(Collectors.joining(" -> "));

        System.out.println("Cycle: " + cyclePath);
    }
}