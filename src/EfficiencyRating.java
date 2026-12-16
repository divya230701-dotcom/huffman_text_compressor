
// FEATURE 3: Compression Efficiency Rating
public class EfficiencyRating {

    // Space saved as a percentage. Can be negative if the encoded data
    // is larger than the original. Returns 0 if originalSize is 0.
    public static double calculateSpaceSaved(int originalSize, int encodedSize) {

        if (originalSize == 0) {
            return 0;
        }

        return ((double) (originalSize - encodedSize) / originalSize) * 100;
    }

    // High   : 50% or more
    // Medium : 20% or more, but below 50%
    // Low    : below 20% (includes zero and negative savings)
    public static String getRating(double savedPercentage) {

        if (savedPercentage >= 50) {
            return "High";
        } else if (savedPercentage >= 20) {
            return "Medium";
        } else {
            return "Low";
        }
    }

    // Negative savings are never shown as a normal saving;
    // they are clearly marked as an increase in size.
    public static String formatSpaceSaved(double savedPercentage) {

        if (savedPercentage < 0) {
            return String.format(
                "0.00%% (no saving - data grew by %.2f%%)",
                -savedPercentage
            );
        }

        return String.format("%.2f%%", savedPercentage);
    }

    // Prints original size, encoded size, space saved and the rating
    public static void display(int originalSize, int encodedSize) {

        if (originalSize == 0) {
            System.out.println("Please compress some text first!");
            return;
        }

        double saved = calculateSpaceSaved(originalSize, encodedSize);

        System.out.println("\nCompression Efficiency Rating:");
        System.out.println("Original Size    : " + originalSize + " bits");
        System.out.println("Encoded Size     : " + encodedSize + " bits");
        System.out.println("Space Saved      : " + formatSpaceSaved(saved));
        System.out.println("Efficiency Rating: " + getRating(saved));
    }
}
