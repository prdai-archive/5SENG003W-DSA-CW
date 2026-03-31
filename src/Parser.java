/**
 * Parser.java
 *
 * Reads "N\nfrom to\n..." and builds a Graph.
 */

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Parser {

    public static Graph parse(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            int n = Integer.parseInt(reader.readLine().trim());
            Graph g = new Graph(n);
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (line.isEmpty()) continue;
                int space = line.indexOf(' ');
                int from = Integer.parseInt(line.substring(0, space));
                int to   = Integer.parseInt(line.substring(space + 1));
                g.addEdge(from, to);
            }
            return g;
        }
    }
}
