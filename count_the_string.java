import java.util.*;

public class Solution {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();

        int vowels = 0, consonants = 0, digits = 0, special = 0;

        // Word count
        String[] words = s.trim().split("\\s+");
        int wordCount = words.length;

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);

            // Vowels (both cases)
            if (ch == 'a' || ch == 'e' || ch == 'i' ||
                ch == 'o' || ch == 'u' ||
                ch == 'A' || ch == 'E' || ch == 'I' ||
                ch == 'O' || ch == 'U') {
                vowels++;
            }
            // Digits
            else if (ch >= '0' && ch <= '9') {
                digits++;
            }
            // Space → consonant
            else if (ch == ' ') {
                consonants++;
            }
            // English consonants
            else if ((ch >= 'A' && ch <= 'Z') || (ch >= 'a' && ch <= 'z')) {
                consonants++;
            }
            // Everything else
            else {
                special++;
            }
        }

        System.out.println("Words: " + wordCount);
        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);
        System.out.println("Digits: " + digits);
        System.out.println("Special Characters: " + special);
    }
}
