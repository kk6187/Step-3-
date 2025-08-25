import java.util.*;

public class SubstringReplace {

    // Method to find all occurrences of a substring
    public static List<Integer> findOccurrences(String text, String findStr) {
        List<Integer> positions = new ArrayList<>();
        int index = text.indexOf(findStr);
        while (index != -1) {
            positions.add(index);
            index = text.indexOf(findStr, index + findStr.length());
        }
        return positions;
    }

    // Method to manually replace substring
    public static String manualReplace(String text, String findStr, String replaceStr) {
        StringBuilder result = new StringBuilder();
        int i = 0;
        while (i < text.length()) {
            // If substring matches at current position
            if (i <= text.length() - findStr.length() && 
                text.substring(i, i + findStr.length()).equals(findStr)) {
                result.append(replaceStr); // Add replacement
                i += findStr.length(); // Skip original substring
            } else {
                result.append(text.charAt(i)); // Copy character
                i++;
            }
        }
        return result.toString();
    }

    // Method to compare with built-in replace
    public static boolean compareWithBuiltIn(String manual, String text, String findStr, String replaceStr) {
        String builtIn = text.replace(findStr, replaceStr);
        return manual.equals(builtIn);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Take user input
        System.out.println("Enter the main text:");
        String text = sc.nextLine();

        System.out.println("Enter the substring to find:");
        String findStr = sc.nextLine();

        System.out.println("Enter the replacement substring:");
        String replaceStr = sc.nextLine();

        // Step 1: Find occurrences
        List<Integer> positions = findOccurrences(text, findStr);
        System.out.println("Occurrences found at positions: " + positions);

        // Step 2: Manual replacement
        String manualResult = manualReplace(text, findStr, replaceStr);
        System.out.println("Manual Replace Result: " + manualResult);

        // Step 3: Built-in replacement
        String builtInResult = text.replace(findStr, replaceStr);
        System.out.println("Built-in Replace Result: " + builtInResult);

        // Step 4: Comparison
        boolean isSame = compareWithBuiltIn(manualResult, text, findStr, replaceStr);
        System.out.println("Do both results match? " + isSame);

        sc.close();
    }
}
