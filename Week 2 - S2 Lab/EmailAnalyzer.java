import java.util.*;

public class EmailAnalyzer {

    // Validate email
    public static boolean validateEmail(String email) {
        int atPos = email.indexOf('@');
        int lastAt = email.lastIndexOf('@');
        int dotPos = email.lastIndexOf('.');
        return (atPos > 0 && atPos == lastAt && dotPos > atPos + 1 && dotPos < email.length() - 1);
    }

    // Extract parts
    public static String[] extractParts(String email) {
        int atPos = email.indexOf('@');
        int dotPos = email.lastIndexOf('.');
        String username = email.substring(0, atPos);
        String domain = email.substring(atPos + 1);
        String domainName = email.substring(atPos + 1, dotPos);
        String extension = email.substring(dotPos + 1);
        return new String[]{username, domain, domainName, extension};
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<String> emails = new ArrayList<>();

        System.out.println("Enter multiple email addresses (type 'done' to stop):");
        while (true) {
            String email = sc.nextLine();
            if (email.equalsIgnoreCase("done")) break;
            emails.add(email);
        }

        System.out.printf("%-25s %-15s %-20s %-15s %-10s %-10s\n",
                "Email", "Username", "Domain", "DomainName", "Extension", "Valid?");

        for (String email : emails) {
            boolean valid = validateEmail(email);
            if (valid) {
                String[] parts = extractParts(email);
                System.out.printf("%-25s %-15s %-20s %-15s %-10s %-10s\n",
                        email, parts[0], parts[1], parts[2], parts[3], "Yes");
            } else {
                System.out.printf("%-25s %-15s %-20s %-15s %-10s %-10s\n",
                        email, "-", "-", "-", "-", "No");
            }
        }

        sc.close();
    }
}
