
import java.util.Scanner;

public class TextAnalyzer {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a paragraph:");
        String text = sc.nextLine();

        // Word count
        String[] words = text.trim().split("\\s+");
        System.out.println("Word Count: " + words.length);

        // Sentence count
        String[] sentences = text.split("[.!?]+");
        int sentenceCount = 0;

        for (String s : sentences) {
            if (!s.trim().isEmpty()) {
                sentenceCount++;
            }
        }
        System.out.println("Sentence Count: " + sentenceCount);

        // Vowel and consonant count
        int vowels = 0, consonants = 0;

        for (int i = 0; i < text.length(); i++) {
            char ch = Character.toLowerCase(text.charAt(i));

            if (ch >= 'a' && ch <= 'z') {
                if (ch == 'a' || ch == 'e' ||
                    ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonants++;
                }
            }
        }

        System.out.println("Vowels: " + vowels);
        System.out.println("Consonants: " + consonants);

        // Character frequency
        System.out.println("Character Frequency:");

        int[] freq = new int[256];

        for (int i = 0; i < text.length(); i++) {
            char ch = text.charAt(i);

            if (ch != ' ' && ch != '\n') {
                freq[ch]++;
            }
        }

        for (int i = 0; i < 256; i++) {
            if (freq[i] > 0) {
                System.out.println((char)i + " : " + freq[i]);
            }
        }

        // Longest word
        String longest = "";

        for (String word : words) {
            word = word.replaceAll("[^a-zA-Z]", "");

            if (word.length() > longest.length()) {
                longest = word;
            }
        }

        System.out.println("Longest Word: " + longest);

        sc.close();
    }
}
