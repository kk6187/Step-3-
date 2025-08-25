import java.util.Arrays;
import java.util.HashMap;
import java.util.Scanner;

public class StringManipulation {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ask user to enter a sentence with mixed formatting
        System.out.println("Enter a sentence with mixed formatting:");
        String input = scanner.nextLine();

        // 1. trim() - Remove extra spaces
        String trimmed = input.trim();
        System.out.println("Trimmed: " + trimmed);

        // 2. replace() - Replace all spaces with underscores
        String replacedSpaces = trimmed.replace(" ", "_");
        System.out.println("Spaces replaced: " + replacedSpaces);

        // 3. replaceAll() - Remove all digits using regex
        String noDigits = trimmed.replaceAll("\\d", "");
        System.out.println("Digits removed: " + noDigits);

        // 4. split() - Split sentence into words array
        String[] words = noDigits.split("\\s+");
        System.out.println("Words Array: " + Arrays.toString(words));

        // 5. join() - Rejoin words with " | " separator
        String joined = String.join(" | ", words);
        System.out.println("Rejoined: " + joined);

        // Additional Processing:
        String noPunct = removePunctuation(trimmed);
        System.out.println("No punctuation: " + noPunct);

        String capitalized = capitalizeWords(noPunct);
        System.out.println("Capitalized Words: " + capitalized);

        String reversed = reverseWordOrder(noPunct);
        System.out.println("Reversed Order: " + reversed);

        System.out.println("Word Frequency: ");
        countWordFrequency(noPunct);

        scanner.close();
    }

    // Method to remove punctuation
    public static String removePunctuation(String text) {
        return text.replaceAll("\\p{Punct}", "");
    }

    // Method to capitalize each word
    public static String capitalizeWords(String text) {
        String[] words = text.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            if (!word.isEmpty()) {
                sb.append(Character.toUpperCase(word.charAt(0)))
                  .append(word.substring(1).toLowerCase())
                  .append(" ");
            }
        }
        return sb.toString().trim();
    }

    // Method to reverse word order
    public static String reverseWordOrder(String text) {
        String[] words = text.split("\\s+");
        StringBuilder sb = new StringBuilder();
        for (int i = words.length - 1; i >= 0; i--) {
            sb.append(words[i]).append(" ");
        }
        return sb.toString().trim();
    }

    // Method to count word frequency
    public static void countWordFrequency(String text) {
        String[] words = text.toLowerCase().split("\\s+");
        HashMap<String, Integer> frequency = new HashMap<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                frequency.put(word, frequency.getOrDefault(word, 0) + 1);
            }
        }

        for (String key : frequency.keySet()) {
            System.out.println(key + ": " + frequency.get(key));
        }
    }
}
