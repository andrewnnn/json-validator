import org.example.JsonParser;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

import java.io.File;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.stream.Stream;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class JsonTests {
    static int VALID = 0;

    @Test
    void testSingleFile() throws Exception {
        File file = new File("src/test/resources/testcases/pass/pass6.json");
        int result = JsonParser.main(new String[] {file.getPath()});

        int expected = (file.getName().startsWith("pass")) ? VALID : VALID ^ 1;
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @MethodSource("stepFiles")
    void testStepFiles(File file) throws Exception {
        int result = JsonParser.main(new String[] {file.getPath()});

        int expected = (file.getName().startsWith("pass")) ? VALID : VALID ^ 1;
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @MethodSource("failFiles")
    void testFailFiles(File file) throws Exception {
        int result = JsonParser.main(new String[] {file.getPath()});

        int expected = (file.getName().startsWith("pass")) ? VALID : VALID ^ 1;
        assertEquals(expected, result);
    }

    @ParameterizedTest
    @MethodSource("passFiles")
    void testPassFiles(File file) throws Exception {
        int result = JsonParser.main(new String[] {file.getPath()});

        int expected = (file.getName().startsWith("pass")) ? VALID : VALID ^ 1;
        assertEquals(expected, result);
    }

    static Stream<File> stepFiles() {
        return Stream.of(new File("src/test/resources/testcases/pass").listFiles())
                .filter(f -> !f.getName().equals("pass1.json") && !f.getName().equals("pass2.json") &&
                        !f.getName().equals("pass3.json") )
                .sorted();
    }

    public static int getTestNumberFail(File f) {
        String fname = f.getName();
        return Integer.valueOf(fname.substring(4, fname.lastIndexOf('.')));
    }

    static Stream<File> failFiles() {
        File folder = new File("src/test/resources/testcases/fail");
        File[] files = folder.listFiles();
        Arrays.sort(files, new Comparator<File>() {
            @Override
            public int compare(File f1, File f2) {
                // Extract numerical parts from filenames (assuming a pattern like "JobX.script")
                int num1 = extractNumber(f1.getName());
                int num2 = extractNumber(f2.getName());
                return Integer.compare(num1, num2);
            }

            // Helper method to extract the number from a filename
            private int extractNumber(String filename) {
                // Example: "Job123.script" -> extracts "123"
                // Adjust this logic based on your actual filename pattern
                String s = filename.replaceAll("[^\\d]", ""); // Remove non-digit characters
                try {
                    return Integer.parseInt(s);
                } catch (NumberFormatException e) {
                    return 0; // Handle cases where no number is found or parsing fails
                }
            }
        });
        return  Stream.of(files);
    }

    static Stream<File> passFiles() {
        File folder = new File("src/test/resources/testcases/pass");
        return  Stream.of(folder.listFiles()).sorted();
    }
}
