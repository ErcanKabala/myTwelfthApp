import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String inputPath;
        File inputFile;

        while (true) {
            System.out.print("Enter input file path: ");
            inputPath = scanner.nextLine();
            inputFile = new File(inputPath);
            if (inputFile.exists()) {
                break;
            } else {
                System.out.println("File not found! Please try again.");
            }
        }

        System.out.print("Enter output file path: ");
        String outputPath = scanner.nextLine();

        int lineCount = 0;

        try (BufferedReader reader = new BufferedReader(new FileReader(inputFile))) {
            while (reader.readLine() != null) {
                lineCount++;
            }
        } catch (IOException e) {
            System.out.println("Error reading file.");
            return;
        }

        System.out.println("File: " + inputPath);
        System.out.println("Number of lines: " + lineCount);

        try (PrintWriter writer = new PrintWriter(new FileWriter(outputPath))) {
            writer.println("File: " + inputPath);
            writer.println("Number of lines: " + lineCount);
            System.out.println("Results saved to: " + outputPath);
        } catch (IOException e) {
            System.out.println("Error writing output file.");
        }
    }
}