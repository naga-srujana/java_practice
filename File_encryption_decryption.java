import java.io.*;
import java.util.Scanner;

public class File_encryption_decryption {
    private static final int SHIFT_VALUE = 3;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter mode (e for encrypt, d for decrypt): ");
        String mode = scanner.nextLine().trim().toLowerCase();

        System.out.print("Enter input file path: ");
        String inputFilePath = scanner.nextLine();

        System.out.print("Enter output file path: ");
        String outputFilePath = scanner.nextLine();

        try {
            if (mode.equals("e")) {
                processFile(inputFilePath, outputFilePath, SHIFT_VALUE);
                System.out.println("File encrypted successfully!");
            } else if (mode.equals("d")) {
                processFile(inputFilePath, outputFilePath, -SHIFT_VALUE);
                System.out.println("File decrypted successfully!");
            } else {
                System.out.println("Invalid mode. Please enter 'e' or 'd'.");
            }
        } catch (IOException e) {
            System.err.println("Error during file operation: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }

    private static void processFile(String inputPath, String outputPath, int shift) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(inputPath));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputPath))) {

            int character;
            while ((character = reader.read()) != -1) {
                writer.write(character + shift);
            }
        }
    }
}
