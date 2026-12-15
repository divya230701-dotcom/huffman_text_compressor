
public class HuffmanNode {

    char character;
    int frequency;

    HuffmanNode left;
    HuffmanNode right;

    // Constructor
    public HuffmanNode(char character, int frequency) {

        this.character = character;
        this.frequency = frequency;

        this.left = null;
        this.right = null;
    }

    // Constructor for internal tree nodes
    public HuffmanNode(int frequency, HuffmanNode left, HuffmanNode right) {

        this.character = '\0';
        this.frequency = frequency;

        this.left = left;
        this.right = right;
    }
}
