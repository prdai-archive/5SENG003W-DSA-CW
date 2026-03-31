/**
 * Main.java
 *
 * Usage: java Main <input_file.txt>
 */

import java.io.IOException;

public class Main {

    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Usage: java Main <input_file.txt>");
            System.exit(1);
        }

        String filePath = args[0];
        System.out.println("Reading graph from: " + filePath);

        try {
            Graph graph = Parser.parse(filePath);
            Checker.check(graph);
        } catch (IOException e) {
            System.err.println("Error reading file: " + e.getMessage());
            System.exit(1);
        } catch (IllegalArgumentException e) {
            System.err.println("Error parsing graph: " + e.getMessage());
            System.exit(1);
        }
    }
}
