import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class TextAnalyzer {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("Enter a sentence:");
        String text = sc.nextLine().toLowerCase();

        String[] words = text.split("\\s+");

        HashMap<String, Integer> frequency = new HashMap<>();

        int longestLength = 0;
        String longestWord = "";

        for (String word : words) {

            word = word.replaceAll("[^a-z]", "");

            if (word.isEmpty()) {
                continue;
            }

            frequency.put(word, frequency.getOrDefault(word, 0) + 1);

            if (word.length() > longestLength) {
                longestLength = word.length();
                longestWord = word;
            }
        }

        System.out.println("\n----- Analysis Report -----");

        System.out.println("Total Words: " + words.length);
        System.out.println("Unique Words: " + frequency.size());
        System.out.println("Longest Word: " + longestWord);

        System.out.println("\nWord Frequency:");

        for (Map.Entry<String, Integer> entry : frequency.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }

        sc.close();
    }
}