import java.util.HashSet;
import java.util.Locale;

public class Dictionary {
    private final HashSet<String> validWords = new HashSet<>();

    public boolean addWord(String word) throws InvalidWordException {
        if (word == null || !word.trim().matches("[A-Za-z]+")) {
            throw new InvalidWordException("Enter one word using letters only.");
        }
        return validWords.add(word.trim().toLowerCase(Locale.ROOT));
    }

    public boolean containsWord(String word) {
        return word != null && validWords.contains(word.trim().toLowerCase(Locale.ROOT));
    }

    public void displayDictionary() {
        validWords.stream().sorted().forEach(System.out::println);
    }
}
