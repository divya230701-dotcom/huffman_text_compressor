import java.util.Scanner;

/**
 * Feature 2: Compare Two Texts
 * Compresses two texts independently and highlights the better result.
 */
public class TextComparator {

    // Compression numbers for one text
    public static class Result {
        public String text;
        public int originalBits;
        public int compressedBits;
        public double savedPercent;
    }

    // Compress one text using its OWN compressor object,
    // so the two texts never share frequencies or codes.
    public Result compressOne(String text) {

        HuffmanCompressor compressor = new HuffmanCompressor();
        compressor.compress(text);

        Result r = new Result();
        r.text = text;
        r.originalBits = compressor.originalBits;
        r.compressedBits = compressor.compressedBits;
        r.savedPercent = r.originalBits == 0
                ? 0
                : ((double) (r.originalBits - r.compressedBits) / r.originalBits) * 100;

        return r;
    }

    // Menu entry point called from Main
    public void run(Scanner sc) {

        System.out.println("Enter first text:");
        String text1 = sc.nextLine();

        System.out.println("Enter second text:");
        String text2 = sc.nextLine();

        if (text1.isEmpty() || text2.isEmpty()) {
            System.out.println("Both texts must be non-empty!");
            return;
        }

        Result a = compressOne(text1);
        Result b = compressOne(text2);

        System.out.println("\n========== COMPARE TWO TEXTS ==========");
        printResult("Text 1", a);
        printResult("Text 2", b);

        System.out.println("---------------------------------------");

        // Better result = higher percentage of space saved
        if (Math.abs(a.savedPercent - b.savedPercent) < 0.005) {
            System.out.println("Result: Both texts compress equally well.");
        } else if (a.savedPercent > b.savedPercent) {
            System.out.println(">>> Text 1 compresses BETTER ("
                    + String.format("%.2f", a.savedPercent - b.savedPercent)
                    + "% more space saved)");
        } else {
            System.out.println(">>> Text 2 compresses BETTER ("
                    + String.format("%.2f", b.savedPercent - a.savedPercent)
                    + "% more space saved)");
        }
    }

    private void printResult(String label, Result r) {
        System.out.println(label + ": \"" + r.text + "\"");
        System.out.println("  Original Size  : " + r.originalBits + " bits");
        System.out.println("  Compressed Size: " + r.compressedBits + " bits");
        System.out.printf("  Space Saved    : %.2f%%%n", r.savedPercent);
    }
}
