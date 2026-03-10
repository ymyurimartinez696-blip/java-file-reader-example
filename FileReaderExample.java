import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

/**
 * Utility class to read a text file line by line.
 * This example demonstrates how to open and read a plain text file in Java.
 */
public class FileReaderExample {

    /**
     * Reads a text file and prints its content to the console.
     * 
     * @param filePath Path of the file to read
     */
    public static void readFile(String filePath) {
        try {
            BufferedReader reader = new BufferedReader(new FileReader(filePath));
            String line;

            // Read file line by line
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            reader.close();
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        }
    }

    /**
     * Main method to test the readFile method.
     */
    public static void main(String[] args) {

        String path = "example.txt";

        System.out.println("Reading file content:\n");

        readFile(path);
    }

}https://www.onlinegdb.com/online_java_compiler#