
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        HuffmanCompressor compressor = new HuffmanCompressor();
        HistoryManager history = new HistoryManager();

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
            System.out.println("7. View Compression History");
            System.out.println("8. Search Compression History");
            System.out.println("9. Delete History Record");
            System.out.println("10. Compression Efficiency Rating");
            System.out.println("11. Exit");

            choice = readInt(sc, "\nEnter your choice: ");

            switch (choice) {

                case 1:

                    System.out.println("Enter your text:");
                    originalText = sc.nextLine();

                    compressedText = "";

                    System.out.println("Text saved successfully!");

                    break;

                case 2:

                    if (originalText.isEmpty()) {

                        System.out.println("Please enter text first!");

                    } else {

                        compressedText = compressor.compress(originalText);

                        System.out.println("Text compressed successfully!");
                        System.out.println("Compressed Text: " + compressedText);

                        int originalSize = originalText.length() * 8;
                        int compressedSize = compressedText.length();

                        history.saveCompression(
                                originalText,
                                compressedText,
                                originalSize,
                                compressedSize
                        );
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

                    history.viewHistory();
                    break;

                case 8:

                    int searchId = readInt(
                            sc, "Enter Record ID to search: "
                    );

                    history.searchHistory(searchId);
                    break;

                case 9:

                    int deleteId = readInt(
                            sc, "Enter Record ID to delete: "
                    );

                    history.deleteHistory(deleteId);
                    break;

                case 10:

                    if (compressedText.isEmpty()) {

                        System.out.println("Please compress text first!");

                    } else {

                        EfficiencyRating.display(
                                compressor.originalBits,
                                compressor.compressedBits
                        );
                    }

                    break;

                case 11:

                    System.out.println(
                            "Thank you for using Huffman Compressor!"
                    );

                    break;

                default:

                    System.out.println("Invalid choice! Try again.");
            }

        } while (choice != 11);

        sc.close();
    }

    // Method to read valid integer input
    private static int readInt(Scanner sc, String prompt) {

        while (true) {

            System.out.print(prompt);

            String line = sc.nextLine().trim();

            try {

                return Integer.parseInt(line);

            } catch (NumberFormatException e) {

                System.out.println(
                        "Invalid input! Please enter a number."
                );
            }
        }
    }
}
