package test;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import java.io.*;
import java.nio.file.*;
import java.util.List;

public class StudentFilterTest {
    private Path tempInput;
    private Path tempOutput;

    @BeforeEach
    void setUp() throws IOException {
        // 1. Create temporary files
        tempInput = Files.createTempFile("testInput", ".txt");
        tempOutput = Files.createTempFile("testOutput", ".txt");

        // 2. Save data from a list to the temporary input file
        List<String> testData = List.of(
                "John 5",
                "Anna 4",
                "Mike 3",
                "Kate 5"
        );
        Files.write(tempInput, testData);
    }

    @Test
    void testFilterGradeFive() throws IOException {
        // 3. Call the callable method
        StudentFilter.filterGradeFive(tempInput.toString(), tempOutput.toString());

        // 4. Read result and compare with expected result
        // Note: Using a joined string to match the format of the output file
        String result = Files.readString(tempOutput).trim();
        String expected = "John 5\nKate 5".trim();

        // Standardize line breaks for comparison if necessary
        assertEquals(expected.replace("\r\n", "\n"), result.replace("\r\n", "\n"));
    }

    @AfterEach
    void tearDown() throws IOException {
        // Cleanup temporary files
        Files.deleteIfExists(tempInput);
        Files.deleteIfExists(tempOutput);
    }
}