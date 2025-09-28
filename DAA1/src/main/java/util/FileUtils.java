package util;

import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class FileUtils {

    private static final String RESULTS_DIR = "src/results/";

    static {
        try {
            Files.createDirectories(Paths.get(RESULTS_DIR));
        } catch (IOException e) {
            throw new RuntimeException("Could not create results directory", e);
        }
    }

    public static void appendToFile(String filename, String content) {
        try (FileWriter fw = new FileWriter(RESULTS_DIR + filename, true)) {
            fw.write(content + System.lineSeparator());
        } catch (IOException e) {
            throw new RuntimeException("Error writing to file: " + filename, e);
        }
    }

    public static void overwriteFile(String filename, String content) {
        try (FileWriter fw = new FileWriter(RESULTS_DIR + filename, false)) {
            fw.write(content + System.lineSeparator());
        } catch (IOException e) {
            throw new RuntimeException("Error writing to file: " + filename, e);
        }
    }
}
