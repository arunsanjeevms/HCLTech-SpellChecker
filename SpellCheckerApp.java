import java.util.Scanner;

public class SpellCheckerApp {
    private static final Scanner inputScanner = new Scanner(System.in);

    public static void main(String[] args) {
        Dictionary dictionary = new Dictionary();
        try {
            for (String word : new String[]{"java", "is", "a", "good", "language"}) {
                dictionary.addWord(word);
            }
        } catch (InvalidWordException e) {
            System.out.println(e.getMessage());
            return;
        }

        SpellChecker checker = new SpellChecker(dictionary);
        while (true) {
            System.out.println("Enter a sentence:");
            if (!inputScanner.hasNextLine()) {
                return;
            }
            try {
                checker.checkSentence(inputScanner.nextLine());
            } catch (IllegalArgumentException e) {
                System.out.println(e.getMessage());
                continue;
            }
            checker.displayMisspelledWords();

            while (true) {
                System.out.println("Enter a word to add or type /skip:");
                if (!inputScanner.hasNextLine()) {
                    return;
                }
                String word = inputScanner.nextLine();
                if (word.trim().equalsIgnoreCase("/skip")) {
                    break;
                }
                try {
                    boolean added = dictionary.addWord(word);
                    System.out.println(added ? "Word added." : "Word already exists.");
                    break;
                } catch (InvalidWordException e) {
                    System.out.println(e.getMessage());
                }
            }

            System.out.println("Check another sentence? (y/n)");
            if (!inputScanner.hasNextLine()) {
                return;
            }
            String answer = inputScanner.nextLine().trim();
            if (!answer.equalsIgnoreCase("y") && !answer.equalsIgnoreCase("yes")) {
                return;
            }
        }
    }
}
