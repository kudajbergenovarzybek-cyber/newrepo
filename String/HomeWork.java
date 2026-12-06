package String;

public class HomeWork {

    public static void main(String[] args) {
        taskA();
        taskB();
        taskC();
    }

    // A: Password Rules
    static boolean isStrongPassword(String password) {
        boolean hasUpper = false;
        boolean hasLower = false;
        boolean hasDigit = false;

        for (int i = 0; i < password.length(); i++) {
            char c = password.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                hasUpper = true;
            } else if (c >= 'a' && c <= 'z') {
                hasLower = true;
            } else if (c >= '0' && c <= '9') {
                hasDigit = true;
            }
        }

        boolean longEnough = password.length() >= 8;

        if (!longEnough) System.out.println("  - меньше 8 символов");
        if (!hasUpper)   System.out.println("  - нет заглавной буквы");
        if (!hasLower)   System.out.println("  - нет строчной буквы");
        if (!hasDigit)   System.out.println("  - нет цифры");

        return longEnough && hasUpper && hasLower && hasDigit;
    }

    static void taskA() {
        System.out.println("=== A: Password Rules ===");
        String[] tests = {"Java2026x", "java2026x", "Ja1", "JAVAJAVA1"};
        for (int i = 0; i < tests.length; i++) {
            System.out.println(tests[i] + ":");
            System.out.println("  strong = " + isStrongPassword(tests[i]));
        }
    }

    // B: Simple Encoder
    static String encode(String text) {
        String result = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (c >= 'A' && c <= 'Z') {
                if (c == 'Z') {
                    result += 'A';
                } else {
                    result += (char) (c + 1);
                }
            } else {
                result += c;
            }
        }
        return result;
    }

    static void taskB() {
        System.out.println("=== B: Simple Encoder ===");
        System.out.println("JAVA -> " + encode("JAVA"));
        System.out.println("XYZ -> " + encode("XYZ"));
        System.out.println("Hi Zoe! -> " + encode("Hi Zoe!"));
    }

    // C: Character Frequency
    static void printFrequency(String text) {
        String output = "";
        for (int i = 0; i < text.length(); i++) {
            char c = text.charAt(i);
            if (text.indexOf(c) != i) {
                continue;
            }
            int count = 0;
            for (int j = 0; j < text.length(); j++) {
                if (text.charAt(j) == c) {
                    count++;
                }
            }
            if (!output.isEmpty()) {
                output += ", ";
            }
            output += c + ":" + count;
        }
        System.out.println(text + " -> " + output);
    }

    static void taskC() {
        System.out.println("=== C: Character Frequency ===");
        printFrequency("banana");
        printFrequency("hello world");
    }
}