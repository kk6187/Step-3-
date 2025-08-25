import java.util.Scanner;

public class ASCIIProcessor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user to enter a string
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Process each character
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);
            int ascii = (int) ch;

            System.out.println("\nCharacter: " + ch + " | ASCII: " + ascii);

            // Classify character
            String type = classifyCharacter(ch);
            System.out.println("Type: " + type);

            // If it's a letter, show upper and lower versions
            if (Character.isLetter(ch)) {
                char upper = Character.toUpperCase(ch);
                char lower = Character.toLowerCase(ch);
                System.out.println("Uppercase: " + upper + " (ASCII: " + (int) upper + ")");
                System.out.println("Lowercase: " + lower + " (ASCII: " + (int) lower + ")");
                System.out.println("Difference (Upper - Lower): " + ((int) upper - (int) lower));
            }

            // Toggle case demo
            if (Character.isLetter(ch)) {
                System.out.println("Toggled Case: " + toggleCase(ch));
            }
        }

        // Display ASCII Table (range 65-90 i.e., A-Z)
        System.out.println("\nASCII Table (65–90):");
        displayASCIITable(65, 90);

        // Caesar cipher example
        System.out.print("\nEnter shift value for Caesar Cipher: ");
        int shift = scanner.nextInt();
        String encrypted = caesarCipher(input, shift);
        System.out.println("Caesar Cipher (shift " + shift + "): " + encrypted);

        // Convert string to ASCII array
        int[] asciiArray = stringToASCII(input);
        System.out.print("ASCII Array: ");
        for (int val : asciiArray) {
            System.out.print(val + " ");
        }
        System.out.println();

        // Convert ASCII array back to string
        String convertedBack = asciiToString(asciiArray);
        System.out.println("Converted Back to String: " + convertedBack);

        scanner.close();
    }

    // Method to classify character type
    public static String classifyCharacter(char ch) {
        if (Character.isUpperCase(ch)) return "Uppercase Letter";
        else if (Character.isLowerCase(ch)) return "Lowercase Letter";
        else if (Character.isDigit(ch)) return "Digit";
        else return "Special Character";
    }

    // Method to convert case using ASCII manipulation
    public static char toggleCase(char ch) {
        if (ch >= 'A' && ch <= 'Z') {
            return (char) (ch + 32); // Upper to Lower
        } else if (ch >= 'a' && ch <= 'z') {
            return (char) (ch - 32); // Lower to Upper
        } else {
            return ch; // Non-alphabet unchanged
        }
    }

    // Method to implement Caesar cipher
    public static String caesarCipher(String text, int shift) {
        StringBuilder result = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                char shifted = (char) ((ch - base + shift) % 26 + base);
                result.append(shifted);
            } else {
                result.append(ch); // Keep digits/symbols unchanged
            }
        }
        return result.toString();
    }

    // Method to create ASCII table for a range
    public static void displayASCIITable(int start, int end) {
        for (int i = start; i <= end; i++) {
            System.out.println(i + " -> " + (char) i);
        }
    }

    // Method to convert string to ASCII array
    public static int[] stringToASCII(String text) {
        int[] asciiValues = new int[text.length()];
        for (int i = 0; i < text.length(); i++) {
            asciiValues[i] = (int) text.charAt(i);
        }
        return asciiValues;
    }

    // Method to convert ASCII array back to string
    public static String asciiToString(int[] asciiValues) {
        StringBuilder sb = new StringBuilder();
        for (int val : asciiValues) {
            sb.append((char) val);
        }
        return sb.toString();
    }
}
