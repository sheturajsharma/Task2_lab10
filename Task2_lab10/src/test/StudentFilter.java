package test;

import java.io.*;
import java.util.regex.*;

public class StudentFilter {

    /**
     * Filters students with grade 5 using Regular Expressions.
     * @param inputPath Path to the source file
     * @param outputPath Path to the destination file
     */
    public static void filterGradeFive(String inputPath, String outputPath) throws IOException {
        // Regex pattern to look for the digit 5
        Pattern pattern = Pattern.compile("5");

        try (BufferedReader reader = new BufferedReader(new FileReader(inputPath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {

            String line;
            while ((line = reader.readLine()) != null) {
                Matcher matcher = pattern.matcher(line);

                // If the regex finds a '5' anywhere in the line
                if (matcher.find()) {
                    writer.write(line);
                    writer.newLine();
                }
            }
            // try-with-resources automatically flushes and closes the streams here
        }
    }
}