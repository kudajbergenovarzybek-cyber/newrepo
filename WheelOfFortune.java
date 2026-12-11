import java.util.Scanner;

public class WheelOfFortune {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        String[] words = {"JAVA", "COMPUTER", "KEYBOARD", "PROGRAM", "ARRAY"};
        String word = words[(int) (Math.random() * words.length)];

        boolean[] revealed = new boolean[word.length()];
        String used = "";
        int score = 0;
        int attempts = 6;
        int openedTotal = 0;

        while (attempts > 0 && openedTotal < word.length()) {
            System.out.print("\nWord: ");
            for (int i = 0; i < word.length(); i++) {
                if (revealed[i]) {
                    System.out.print(word.charAt(i) + " ");
                } else {
                    System.out.print("_ ");
                }
            }
            System.out.println();
            System.out.println("Used letters: " + used);
            System.out.println("Score: " + score + ", attempts: " + attempts);

            System.out.print("Guess: ");
            String input = scanner.nextLine().toUpperCase();

            if (input.length() != 1 || input.charAt(0) < 'A' || input.charAt(0) > 'Z') {
                System.out.println("Invalid input! Enter one letter A-Z.");
                continue;
            }

            char letter = input.charAt(0);

            if (used.indexOf(letter) != -1) {
                System.out.println("You already used this letter!");
                continue;
            }
            used = used + letter + " ";

            int found = 0;
            for (int i = 0; i < word.length(); i++) {
                if (word.charAt(i) == letter) {
                    revealed[i] = true;
                    found++;
                }
            }

            if (found > 0) {
                score = score + found * 10;
                openedTotal = openedTotal + found;
                System.out.println("Correct!");
            } else {
                attempts--;
                System.out.println("Wrong!");
            }
        }

        if (openedTotal == word.length()) {
            System.out.println("\nYou win!");
        } else {
            System.out.println("\nYou lose!");
        }
        System.out.println("Word: " + word);
        System.out.println("Score: " + score);
    }
}