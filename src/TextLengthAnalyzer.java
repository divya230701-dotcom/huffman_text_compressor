public class TextLengthAnalyzer {
     public void analyzeText(String text) {

        int totalCharacters = text.length();
        int charactersWithoutSpaces = 0;
        int words = 0;
        int letters = 0;
        int digits = 0;
        int spaces = 0;
        int specialCharacters = 0;
        int sentences = 0;
        int lines = 1;

        for (int i = 0; i < text.length(); i++) {

            char ch = text.charAt(i);

            if (ch != ' ' && ch != '\n' && ch != '\t') {
                charactersWithoutSpaces++;
            }

            if (Character.isLetter(ch)) {
                letters++;
            }
            else if (Character.isDigit(ch)) {
                digits++;
            }
            else if (ch == ' ') {
                spaces++;
            }
            else if (ch == '\n') {
                lines++;
            }
            else if (ch != '\t' && ch != '\r') {
                specialCharacters++;
            }

            if (ch == '.' || ch == '!' || ch == '?') {
                sentences++;
            }
        }

        String trimmedText = text.trim();

        if (!trimmedText.isEmpty()) {
            String[] wordArray = trimmedText.split("\\s+");
            words = wordArray.length;
        }

        System.out.println("\n====== TEXT LENGTH ANALYZER ======");
        System.out.println("Total Characters: " + totalCharacters);
        System.out.println("Characters Without Spaces: " + charactersWithoutSpaces);
        System.out.println("Total Words: " + words);
        System.out.println("Total Letters: " + letters);
        System.out.println("Total Digits: " + digits);
        System.out.println("Total Spaces: " + spaces);
        System.out.println("Special Characters: " + specialCharacters);
        System.out.println("Total Sentences: " + sentences);
        System.out.println("Total Lines: " + lines);
        System.out.println("==================================");
    }
}
