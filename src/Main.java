
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HuffmanCompressor compressor = new HuffmanCompressor();

        String originalText = "";
        String compressedText = "";

        int choice;

        do {

            System.out.println("\n=================================");
            System.out.println("      HUFFMAN TEXT COMPRESSOR");
            System.out.println("=================================");

            System.out.println("1. Enter Text");
            System.out.println("2. Compress Text");
            System.out.println("3. Decompress Text");
            System.out.println("4. View Character Frequencies");
            System.out.println("5. View Huffman Codes");
            System.out.println("6. View Compression Statistics");
            System.out.println("7. Exit");

            System.out.print("\nEnter your choice: ");

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    System.out.println("Enter your text:");
                    originalText = sc.nextLine();
                    System.out.println("Text saved successfully!");
                    break;

                case 2:
                    if (originalText.isEmpty()) {
                        System.out.println("Please enter text first!");
                    } else {
                        compressedText = compressor.compress(originalText);
                        System.out.println("Text compressed successfully!");
                        System.out.println("Compressed Text: " + compressedText);
                    }
                    break;

                case 3:
                    if (compressedText.isEmpty()) {
                        System.out.println("Please compress text first!");
                    } else {
                        String result = compressor.decompress(compressedText);
                        System.out.println("Decompressed Text: " + result);
                    }
                    break;

                case 4:
                    compressor.displayFrequencies();
                    break;

                case 5:
                    compressor.displayCodes();
                    break;

                case 6:
                    compressor.displayStatistics();
                    break;

                case 7:
                    System.out.println("Thank you for using Huffman Compressor!");
                    break;

                default:
                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 7);

        sc.close();
    }
}
