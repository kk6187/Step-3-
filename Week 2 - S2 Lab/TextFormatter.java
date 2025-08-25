import java.util.*;

public class TextFormatter {

    // Split words manually
    public static List<String> splitWords(String text) {
        List<String> words = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == ' ') {
                if (i > start) {
                    words.add(text.substring(start, i));
                }
                start = i + 1;
            }
        }
        if (start < text.length()) {
            words.add(text.substring(start));
        }
        return words;
    }

    // Justify text
    public static List<String> justifyText(List<String> words, int width) {
        List<String> lines = new ArrayList<>();
        int i = 0;
        while (i < words.size()) {
            int lineLen = words.get(i).length();
            int j = i + 1;
            while (j < words.size() && lineLen + 1 + words.get(j).length() <= width) {
                lineLen += 1 + words.get(j).length();
                j++;
            }
            StringBuilder line = new StringBuilder();
            int gaps = j - i - 1;

            if (j == words.size() || gaps == 0) {
                for (int k = i; k < j; k++) {
                    line.append(words.get(k)).append(" ");
                }
                line.deleteCharAt(line.length() - 1);
                while (line.length() < width) line.append(" ");
            } else {
                int spaces = (width - lineLen) / gaps;
                int extra = (width - lineLen) % gaps;
                for (int k = i; k < j; k++) {
                    line.append(words.get(k));
                    if (k < j - 1) {
                        for (int s = 0; s <= spaces + (extra-- > 0 ? 1 : 0); s++) line.append(" ");
                    }
                }
            }
            lines.add(line.toString());
            i = j;
        }
        return lines;
    }

    // Center align text
    public static List<String> centerAlign(List<String> words, int width) {
        List<String> lines = new ArrayList<>();
        StringBuilder line = new StringBuilder();
        for (String word : words) {
            if (line.length() + word.length() + 1 > width) {
                int padding = (width - line.length()) / 2;
                String spaces = " ".repeat(padding);
                lines.add(spaces + line.toString());
                line = new StringBuilder();
            }
            if (line.length() > 0) line.append(" ");
            line.append(word);
        }
        if (line.length() > 0) {
            int padding = (width - line.length()) / 2;
            String spaces = " ".repeat(padding);
            lines.add(spaces + line.toString());
        }
        return lines;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text:");
        String text = sc.nextLine();
        System.out.println("Enter line width:");
        int width = sc.nextInt();

        List<String> words = splitWords(text);
        List<String> justified = justifyText(words, width);
        List<String> centered = centerAlign(words, width);

        System.out.println("\nOriginal Text:\n" + text);
        System.out.println("\nJustified Text:");
        for (String line : justified) System.out.println(line + " |" + line.length());

        System.out.println("\nCenter-Aligned Text:");
        for (String line : centered) System.out.println(line + " |" + line.length());

        sc.close();
    }
}
