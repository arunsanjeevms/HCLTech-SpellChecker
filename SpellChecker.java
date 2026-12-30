import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class SpellChecker {
    private final Dictionary dictionary;
    private final ArrayList<String> misspelledWords = new ArrayList<>();

    public SpellChecker(Dictionary dictionary) {
        this.dictionary = dictionary;
    }

    public void checkSentence(String sentence) {
        misspelledWords.clear();
        Matcher words = Pattern.compile("[A-Za-z]+").matcher(sentence == null ? "" : sentence);
        if (!words.find()) {
            throw new IllegalArgumentException("Enter a sentence with at least one English letter.");
        }
        do {
            String word = words.group();
            if (!dictionary.containsWord(word)) {
                misspelledWords.add(word);
            }
        } while (words.find());
    }

    public void displayMisspelledWords() {
        if (misspelledWords.isEmpty()) {
            System.out.println("No unknown words.");
            return;
        }
        for (String word : misspelledWords) {
            System.out.println(word);
        }
    }
}
