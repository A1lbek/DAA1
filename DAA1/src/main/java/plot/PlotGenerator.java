package plot;

import java.io.FileWriter;
import java.io.IOException;

public class PlotGenerator {
    private final String filename;

    public PlotGenerator(String filename) {
        this.filename = filename;
    }

    public void write(String algorithm, int n, double timeMs, int depth) {
        try (FileWriter writer = new FileWriter(filename, true)) {
            writer.write(algorithm + "," + n + "," + timeMs + "," + depth + "\n");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
}
