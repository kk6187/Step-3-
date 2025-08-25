import java.util.*;

public class StringUtilityApp {
    // StringBuilder for efficient string building
    private static StringBuilder output = new StringBuilder();

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("=== STRING UTILITY APPLICATION ===");

        while (true) {
            System.out.println("\nChoose an option:");
            System.out.println("1. Text Analysis");
            System.out.println("2. String Transformation");
            System.out.println("3. ASCII Operations");
            System.out.println("4. Performance Testing");
            System.out.println("5. String Comparison Analysis");
            System.out.println("6. Custom String Algorithms");
            System.out.println("7. Exit");

            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    System.out.print("Enter text for analysis: ");
                    String text1 = scanner.nextLine();
                    performTextAnalysis(text1);
                    break;
                case 2:
                    System.out.print("Enter text for transformations: ");
                    String text2 = scanner.nextLine();
                    System.out.println("Enter operations (comma separated: trim,upper,lower,replaceSpace,reverse): ");
                    String[] ops = scanner.nextLine().split(",");
                    System.out.println("Result: " + performTransformations(text2, ops));
                    break;
                case 3:
                    System.out.print("Enter text for ASCII operations: ");
                    String text3 = scanner.nextLine();
                    performASCIIOperations(text3);
                    break;
                case 4:
                    System.out.print("Enter number of iterations for performance test: ");
                    int iterations = scanner.nextInt();
                    performPerformanceTest(iterations);
                    break;
                case 5:
                    System.out.print("Enter strings separated by commas: ");
                    String[] arr = scanner.nextLine().split(",");
                    performComparisonAnalysis(arr);
                    break;
                case 6:
                    System.out.print("Enter text for custom algorithms: ");
                    String text6 = scanner.nextLine();
                    performCustomAlgorithms(text6);
                    break;
                case 7:
                    System.out.println("Exiting... Goodbye!");
                    scanner.close();
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
            displayResults();
        }
    }

    // Method for comprehensive text analysis
    public static void performTextAnalysis(String text) {
        output.append("\n--- TEXT ANALYSIS ---\n");
        output.append("Length: ").append(text.length()).append("\n");

        String[] words = text.trim().split("\\s+");
        output.append("Word Count: ").append(words.length).append("\n");

        String[] sentences = text.split("[.!?]");
        output.append("Sentence Count: ").append(sentences.length).append("\n");

        String[] paragraphs = text.split("\n");
        output.append("Paragraph Count: ").append(paragraphs.length).append("\n");

        // Character frequency
        Map<Character, Integer> freq = new HashMap<>();
        for (char ch : text.toCharArray()) {
            freq.put(ch, freq.getOrDefault(ch, 0) + 1);
        }
        output.append("Character Frequency: ").append(freq).append("\n");
    }

    // Method for string transformations
    public static String performTransformations(String text, String[] operations) {
        StringBuilder sb = new StringBuilder(text);
        for (String op : operations) {
            switch (op.trim().toLowerCase()) {
                case "trim": sb = new StringBuilder(sb.toString().trim()); break;
                case "upper": sb = new StringBuilder(sb.toString().toUpperCase()); break;
                case "lower": sb = new StringBuilder(sb.toString().toLowerCase()); break;
                case "replacespace": sb = new StringBuilder(sb.toString().replace(" ", "_")); break;
                case "reverse": sb.reverse(); break;
                default: break;
            }
        }
        return sb.toString();
    }

    // Method for ASCII operations
    public static void performASCIIOperations(String text) {
        output.append("\n--- ASCII OPERATIONS ---\n");
        for (char ch : text.toCharArray()) {
            output.append(ch).append(" -> ASCII: ").append((int) ch).append("\n");
        }
        // Simple Caesar cipher (shift = 3)
        StringBuilder encrypted = new StringBuilder();
        for (char ch : text.toCharArray()) {
            if (Character.isLetter(ch)) {
                char base = Character.isUpperCase(ch) ? 'A' : 'a';
                encrypted.append((char) ((ch - base + 3) % 26 + base));
            } else {
                encrypted.append(ch);
            }
        }
        output.append("Caesar Cipher (shift 3): ").append(encrypted).append("\n");
    }

    // Method for performance testing
    public static void performPerformanceTest(int iterations) {
        output.append("\n--- PERFORMANCE TEST ---\n");
        long start, end;

        // String
        start = System.nanoTime();
        String s = "";
        for (int i = 0; i < iterations; i++) s += "a";
        end = System.nanoTime();
        output.append("String Time: ").append(end - start).append(" ns\n");

        // StringBuilder
        start = System.nanoTime();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < iterations; i++) sb.append("a");
        end = System.nanoTime();
        output.append("StringBuilder Time: ").append(end - start).append(" ns\n");

        // StringBuffer
        start = System.nanoTime();
        StringBuffer sbf = new StringBuffer();
        for (int i = 0; i < iterations; i++) sbf.append("a");
        end = System.nanoTime();
        output.append("StringBuffer Time: ").append(end - start).append(" ns\n");
    }

    // Method for string comparison analysis
    public static void performComparisonAnalysis(String[] strings) {
        output.append("\n--- STRING COMPARISON ---\n");
        for (int i = 0; i < strings.length; i++) {
            for (int j = i + 1; j < strings.length; j++) {
                output.append(strings[i]).append(" vs ").append(strings[j]).append("\n");
                output.append("equals(): ").append(strings[i].equals(strings[j])).append("\n");
                output.append("equalsIgnoreCase(): ").append(strings[i].equalsIgnoreCase(strings[j])).append("\n");
                output.append("compareTo(): ").append(strings[i].compareTo(strings[j])).append("\n\n");
            }
        }
    }

    // Method for custom algorithms
    public static void performCustomAlgorithms(String text) {
        output.append("\n--- CUSTOM ALGORITHMS ---\n");

        // Palindrome check
        String clean = text.replaceAll("\\s+", "").toLowerCase();
        String reverse = new StringBuilder(clean).reverse().toString();
        output.append("Palindrome: ").append(clean.equals(reverse)).append("\n");

        // Anagram detection (simple example with reversed text)
        char[] arr1 = clean.toCharArray();
        char[] arr2 = reverse.toCharArray();
        Arrays.sort(arr1); Arrays.sort(arr2);
        output.append("Anagram of reverse: ").append(Arrays.equals(arr1, arr2)).append("\n");

        // Pattern matching (check if "test" exists)
        output.append("Contains 'test': ").append(text.toLowerCase().contains("test")).append("\n");
    }

    // Helper method to display results efficiently
    public static void displayResults() {
        System.out.println(output.toString());
        output.setLength(0); // reset
    }
}
