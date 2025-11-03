//Example 1: Writing data into a file

import java.io.FileWriter;
import java.io.IOException;

public class WriteFileExample {
    public static void main(String[] args) {
        try {
            FileWriter writer = new FileWriter("example.txt"); // creates a new file
            writer.write("Hello Shilpa! Welcome to File I/O."); // write data
            writer.close(); // close the file
            System.out.println("Data written successfully.");
        } catch (IOException e) {
            System.out.println("An error occurred.");
        }
    }
}
