import java.util.*;

class SpellChecker {
    private String[] dictionary;

    SpellChecker(String[] dict) {
        this.dictionary = dict;
    }

    // Split sentence into words manually
    public String[] splitWords(String sentence) {
        ArrayList<String> words = new ArrayList<>();
        int start = 0;
        for (int i = 0; i < sentence.length(); i++) {
            char c = sentence.charAt(i);
            if (c == ' ' || c == '.' || c == ',' || c == '!' || c == '?') {
                if (i > start) words.add(sentence.substring(start, i));
                start = i + 1;
            }
        }
        if (start < sentence.length()) {
            words.add(sentence.substring(start));
        }
        return words.toArray(new String[0]);
    }

    // String distance calculation (Levenshtein)
    public int distance(String a, String b) {
        int lenA = a.length(), lenB = b.length();
        int[][] dp = new int[lenA + 1][lenB + 1];
        for (int i = 0; i <= lenA; i++) dp[i][0] = i;
        for (int j = 0; j <= lenB; j++) dp[0][j] = j;
        for (int i = 1; i <= lenA; i++) {
            for (int j = 1; j <= lenB; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1))
                    dp[i][j] = dp[i - 1][j - 1];
                else
                    dp[i][j] = 1 + Math.min(dp[i - 1][j - 1],
                                  Math.min(dp[i - 1][j], dp[i][j - 1]));
            }
        }
        return dp[lenA][lenB];
    }

    // Find closest dictionary word
    public String suggest(String word) {
        int minDist = Integer.MAX_VALUE;
        String suggestion = word;
        for (String dictWord : dictionary) {
            int d = distance(word, dictWord);
            if (d < minDist) {
                minDist = d;
                suggestion = dictWord;
            }
        }
        return (minDist <= 2) ? suggestion : word;
    }

    // Spell check report
    public void check(String sentence) {
        String[] words = splitWords(sentence);
        System.out.printf("%-15s %-15s %-10s %-10s\n",
                          "Word", "Suggestion", "Distance", "Status");
        for (String w : words) {
            String s = suggest(w);
            int d = distance(w, s);
            String status = (w.equals(s)) ? "Correct" : "Misspelled";
            System.out.printf("%-15s %-15s %-10d %-10s\n", w, s, d, status);
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] dict = {"this","is","a","simple","spell","checker","program"};
        SpellChecker sp = new SpellChecker(dict);

        System.out.println("Enter a sentence:");
        String input = sc.nextLine();
        sp.check(input);
    }
}
