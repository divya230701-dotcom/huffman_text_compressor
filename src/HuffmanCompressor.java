
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class HuffmanCompressor {

    HuffmanNode root;

    HashMap<Character, Integer> frequencyMap;
    HashMap<Character, String> huffmanCodes;

    int originalBits;
    int compressedBits;

    // Constructor
    public HuffmanCompressor() {

        frequencyMap = new HashMap<>();
        huffmanCodes = new HashMap<>();

        root = null;

        originalBits = 0;
        compressedBits = 0;
    }

    // Step 1: Calculate character frequencies
    public void calculateFrequencies(String text) {

        frequencyMap.clear();

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            frequencyMap.put(
                ch,
                frequencyMap.getOrDefault(ch, 0) + 1
            );
        }
    }

    // Step 2: Build Huffman Tree
    public void buildHuffmanTree() {

        PriorityQueue<HuffmanNode> pq =
            new PriorityQueue<>(
                (a, b) -> Integer.compare(a.frequency, b.frequency)
            );

        // Create leaf nodes
        for (Map.Entry<Character, Integer> entry :
                frequencyMap.entrySet()) {

            HuffmanNode node = new HuffmanNode(
                entry.getKey(),
                entry.getValue()
            );

            pq.add(node);
        }

        // Combine nodes until only one remains
        while (pq.size() > 1) {

            HuffmanNode left = pq.poll();
            HuffmanNode right = pq.poll();

            HuffmanNode parent = new HuffmanNode(
                left.frequency + right.frequency,
                left,
                right
            );

            pq.add(parent);
        }

        if (!pq.isEmpty()) {
            root = pq.poll();
        } else {
            root = null;
        }
    }

    // Step 3: Generate Huffman Codes
    public void generateCodes(
        HuffmanNode node,
        String code
    ) {

        if (node == null) {
            return;
        }

        // Leaf node
        if (node.left == null && node.right == null) {

            huffmanCodes.put(
                node.character,
                code.isEmpty() ? "0" : code
            );

            return;
        }

        generateCodes(node.left, code + "0");

        generateCodes(node.right, code + "1");
    }

    // Step 4: Compress text
    public String compress(String text) {

        if (text == null || text.isEmpty()) {
            return "";
        }

        calculateFrequencies(text);

        huffmanCodes.clear();

        buildHuffmanTree();

        generateCodes(root, "");

        StringBuilder encodedText = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            encodedText.append(huffmanCodes.get(ch));
        }

        originalBits = text.length() * 8;

        compressedBits = encodedText.length();

        return encodedText.toString();
    }

    // Step 5: Decompress text
    public String decompress(String encodedText) {

        if (encodedText == null || encodedText.isEmpty()
                || root == null) {
            return "";
        }

        StringBuilder decodedText = new StringBuilder();

        // Special case: only one unique character
        if (root.left == null && root.right == null) {

            for (int i = 0; i < encodedText.length(); i++) {
                decodedText.append(root.character);
            }

            return decodedText.toString();
        }

        HuffmanNode current = root;

        for (int i = 0; i < encodedText.length(); i++) {

            char bit = encodedText.charAt(i);

            if (bit == '0') {
                current = current.left;
            } else if (bit == '1') {
                current = current.right;
            } else {
                throw new IllegalArgumentException(
                    "Invalid encoded bit: " + bit
                );
            }

            if (current == null) {
                throw new IllegalArgumentException(
                    "Invalid compressed data"
                );
            }

            // If leaf node is reached
            if (current.left == null && current.right == null) {

                decodedText.append(current.character);

                current = root;
            }
        }

        if (current != root) {
            throw new IllegalArgumentException(
                "Incomplete compressed data"
            );
        }

        return decodedText.toString();
    }

    // Step 6: Display character frequencies
    public void displayFrequencies() {

        if (frequencyMap.isEmpty()) {
            System.out.println("Please compress some text first!");
            return;
        }

        System.out.println("\nCharacter Frequencies:");

        for (Map.Entry<Character, Integer> entry :
                frequencyMap.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }
    }

    // Step 7: Display Huffman Codes
    public void displayCodes() {

        if (huffmanCodes.isEmpty()) {
            System.out.println("Please compress some text first!");
            return;
        }

        System.out.println("\nHuffman Codes:");

        for (Map.Entry<Character, String> entry :
                huffmanCodes.entrySet()) {

            System.out.println(
                entry.getKey() + " : " + entry.getValue()
            );
        }
    }

    // Step 8: Display compression statistics
    public void displayStatistics() {

        if (originalBits == 0) {
            System.out.println("Please compress some text first!");
            return;
        }

        double savedPercentage =
            ((double)(originalBits - compressedBits)
            / originalBits) * 100;

        System.out.println("\nCompression Statistics:");

        System.out.println("Original Size: "
            + originalBits + " bits");

        System.out.println("Compressed Size: "
            + compressedBits + " bits");

        System.out.printf(
            "Space Saved: %.2f%%\n",
            savedPercentage
        );
    }
}
