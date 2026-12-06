package String;

public class Practice {

    public static void main(String[] args) {
        practice7();
//        practice8();
//        practice9();
//        practice10();
//        practice11();
//        practice12();
    }

    // Practice 7: Count vowels
    static int countVowels(String word) {
        String lower = word.toLowerCase();
        int count = 0;
        for (int i = 0; i < lower.length(); i++) {
            char c = lower.charAt(i);
            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') {
                count++;
            }
        }
        return count;
    }

    static void practice7() {
        System.out.println("=== Practice 7: Count vowels ===");
        System.out.println("Education -> " + countVowels("Education"));
        System.out.println("rhythm -> " + countVowels("rhythm"));
    }

    // Practice 8: Count digits
    static int countDigits(String text) {
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= '0' && c <= '9') {
                count++;
            }
        }
        return count;
    }

    static void practice8() {
        System.out.println("=== Practice 8: Count digits ===");
        System.out.println("Java2026! -> " + countDigits("Java2026!"));
        System.out.println("Hello -> " + countDigits("Hello"));
    }

    // Practice 9: Reverse a word
    static String reverse(String word) {
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }
        return reversed;
    }

    static void practice9() {
        System.out.println("=== Practice 9: Reverse ===");
        System.out.println("Programming -> " + reverse("Programming"));
    }

    // Practice 10: Palindrome Checker
    static boolean isPalindrome(String word) {
        String lower = word.toLowerCase();
        return lower.equals(reverse(lower));
    }

    static void practice10() {
        System.out.println("=== Practice 10: Palindrome ===");
        System.out.println("Level -> " + isPalindrome("Level"));
        System.out.println("Java -> " + isPalindrome("Java"));
    }

    // Practice 11: Count Words
    static int countWords(String text) {
        int count = 0;
        boolean inWord = false;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) != ' ') {
                if (!inWord) {
                    count++;
                    inWord = true;
                }
            } else {
                inWord = false;
            }
        }
        return count;
    }

    static void practice11() {
        System.out.println("=== Practice 11: Count words ===");
        System.out.println("\"Java is   fun\" -> " + countWords("Java is   fun"));
        System.out.println("\"  hello   world  \" -> " + countWords("  hello   world  "));
        System.out.println("\"\" -> " + countWords(""));
    }

    // Practice 12: Most Frequent Character
    static char mostFrequentChar(String word) {
        char best = word.charAt(0);
        int bestCount = 0;
        for (int i = 0; i < word.length(); i++) {
            char current = word.charAt(i);
            int count = 0;
            for (int j = 0; j < word.length(); j++) {
                if (word.charAt(j) == current) {
                    count++;
                }
            }
            if (count > bestCount) {
                bestCount = count;
                best = current;
            }
        }
        return best;
    }

    static void practice12() {
        System.out.println("=== Practice 12: Most frequent char ===");
        System.out.println("banana -> " + mostFrequentChar("banana"));
        System.out.println("abcabc -> " + mostFrequentChar("abcabc"));
    }
}