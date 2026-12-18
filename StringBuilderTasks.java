import java.util.Scanner;

public class StringBuilderTasks {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
//        task1();
//        task2();
//        task3();
//        task4();
//        task5();
//        task6();
//        task7();
//        task8();
//        task9();
        task10();
    }

    // Task 1: Build a Sentence
    static void task1() {
        System.out.println("=== Task 1 ===");
        StringBuilder sb = new StringBuilder();
        sb.append("Java");
        sb.append(" ");
        sb.append("is");
        sb.append(" ");
        sb.append("fun");
        System.out.println(sb);
    }

    // Task 2: Fix a Sentence
    static void task2() {
        System.out.println("=== Task 2 ===");
        StringBuilder sb = new StringBuilder("I love programming");
        int position = sb.indexOf("programming");
        sb.insert(position, "Java ");
        System.out.println(sb);
    }

    // Task 3: Remove Unnecessary Text
    static void task3() {
        System.out.println("=== Task 3 ===");
        StringBuilder sb = new StringBuilder("Hello beautiful world");
        int start = sb.indexOf("beautiful");
        sb.delete(start, start + "beautiful ".length());
        System.out.println(sb);
    }

    // Task 4: Correct a Typo
    static void task4() {
        System.out.println("=== Task 4 ===");
        StringBuilder sb = new StringBuilder("I like Pythin");
        sb.setCharAt(sb.length() - 2, 'o');
        System.out.println(sb);
    }

    // Task 5: Reverse User Input
    static void task5() {
        System.out.println("=== Task 5 ===");
        System.out.print("Enter word: ");
        String word = sc.nextLine();
        StringBuilder sb = new StringBuilder(word);
        sb.reverse();
        System.out.println("Original: " + word);
        System.out.println("Reversed: " + sb);
    }

    // Task 6: Build a Number Sequence
    static void task6() {
        System.out.println("=== Task 6 ===");
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        sc.nextLine();
        if (n < 1) {
            System.out.println("Invalid number.");
            return;
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= n; i++) {
            sb.append(i);
            if (i < n) {
                sb.append(", ");
            }
        }
        System.out.println("Result: " + sb);
    }

    // Task 7: Remove All Spaces
    static void task7() {
        System.out.println("=== Task 7 ===");
        System.out.print("Enter sentence: ");
        StringBuilder sb = new StringBuilder(sc.nextLine());
        for (int i = sb.length() - 1; i >= 0; i--) {
            if (sb.charAt(i) == ' ') {
                sb.deleteCharAt(i);
            }
        }
        System.out.println("Result: " + sb);
    }

    // Task 8: Replace Digits with Stars
    static void task8() {
        System.out.println("=== Task 8 ===");
        System.out.print("Enter text: ");
        StringBuilder sb = new StringBuilder(sc.nextLine());
        for (int i = 0; i < sb.length(); i++) {
            char c = sb.charAt(i);
            if (c >= '0' && c <= '9') {
                sb.setCharAt(i, '*');
            }
        }
        System.out.println("Result: " + sb);
    }

    // Task 9: Simple Text Editor
    static void task9() {
        System.out.println("=== Task 9 ===");
        StringBuilder text = new StringBuilder("Hello");
        boolean running = true;

        while (running) {
            System.out.println("===== TEXT EDITOR =====");
            System.out.println("1. Append text");
            System.out.println("2. Insert text");
            System.out.println("3. Delete character");
            System.out.println("4. Reverse text");
            System.out.println("5. Show text");
            System.out.println("6. Exit");
            System.out.print("Choice: ");
            String choice = sc.nextLine();

            if (choice.equals("1")) {
                System.out.print("Text to append: ");
                text.append(sc.nextLine());
            } else if (choice.equals("2")) {
                System.out.print("Position (0-" + text.length() + "): ");
                int position = sc.nextInt();
                sc.nextLine();
                if (position < 0 || position > text.length()) {
                    System.out.println("Invalid position.");
                } else {
                    System.out.print("Text to insert: ");
                    text.insert(position, sc.nextLine());
                }
            } else if (choice.equals("3")) {
                if (text.length() == 0) {
                    System.out.println("Text is empty.");
                } else {
                    System.out.print("Index (0-" + (text.length() - 1) + "): ");
                    int index = sc.nextInt();
                    sc.nextLine();
                    if (index < 0 || index >= text.length()) {
                        System.out.println("Invalid index.");
                    } else {
                        text.deleteCharAt(index);
                    }
                }
            } else if (choice.equals("4")) {
                text.reverse();
            } else if (choice.equals("5")) {
                System.out.println("Text: " + text);
            } else if (choice.equals("6")) {
                running = false;
            } else {
                System.out.println("Invalid choice.");
            }
        }
    }

    // Task 10: Formatted Student Report
    static void task10() {
        System.out.println("=== Task 10 ===");
        String[] names = new String[3];
        int[] ages = new int[3];
        int[] grades = new int[3];

        for (int i = 0; i < 3; i++) {
            System.out.print("Student " + (i + 1) + " name: ");
            names[i] = sc.nextLine();
            System.out.print("Student " + (i + 1) + " age: ");
            ages[i] = sc.nextInt();
            System.out.print("Student " + (i + 1) + " grade (0-100): ");
            grades[i] = sc.nextInt();
            while (grades[i] < 0 || grades[i] > 100) {
                System.out.print("Invalid grade. Enter 0-100: ");
                grades[i] = sc.nextInt();
            }
            sc.nextLine();
        }

        StringBuilder report = new StringBuilder();
        report.append("===== STUDENT REPORT =====\n");
        int sum = 0;
        for (int i = 0; i < 3; i++) {
            report.append(i + 1).append(". ").append(names[i]);
            report.append(" | Age: ").append(ages[i]);
            report.append(" | Grade: ").append(grades[i]).append("\n");
            sum += grades[i];
        }
        double average = Math.round(sum / 3.0 * 100) / 100.0;
        report.append("Average grade: ").append(average);

        String result = report.toString();
        System.out.println(result);
    }
}