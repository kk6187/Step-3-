import java.util.*;

public class CaesarCipher {

    // Encrypt
    public static String encrypt(String text, int shift) {
        StringBuilder encrypted = new StringBuilder();
        for (char c : text.toCharArray()) {
            if (c >= 'A' && c <= 'Z') {
                encrypted.append((char) ((c - 'A' + shift) % 26 + 'A'));
            } else if (c >= 'a' && c <= 'z') {
                encrypted.append((char) ((c - 'a' + shift) % 26 + 'a'));
            } else {
                encrypted.append(c);
            }
        }
        return encrypted.toString();
    }

    // Decrypt
    public static String decrypt(String text, int shift) {
        return encrypt(text, 26 - (shift % 26));
    }

    // Display ASCII values
    public static void showAscii(String label, String text) {
        System.out.println(label + ": " + text);
        for (char c : text.toCharArray()) {
            System.out.print(c + "(" + (int)c + ") ");
        }
        System.out.println("\n");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter text to encrypt:");
        String text = sc.nextLine();
        System.out.println("Enter shift value:");
        int shift = sc.nextInt();

        showAscii("Original", text);
        String encrypted = encrypt(text, shift);
        showAscii("Encrypted", encrypted);
        String decrypted = decrypt(encrypted, shift);
        showAscii("Decrypted", decrypted);

        System.out.println("Decryption valid? " + decrypted.equals(text));
        sc.close();
    }
}
