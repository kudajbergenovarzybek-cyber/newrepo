package TwoDArraysHW;

import java.util.Scanner;

public class Homework {

    static Scanner sc = new Scanner(System.in);


    static int[] readArray(int n) {
        int[] a = new int[n];
        System.out.println("Enter " + n + " integers:");
        for (int i = 0; i < n; i++) a[i] = sc.nextInt();
        return a;
    }

    static String arr(int[] a) {
        StringBuilder sb = new StringBuilder("{");
        for (int i = 0; i < a.length; i++) sb.append(i > 0 ? "," : "").append(a[i]);
        return sb.append("}").toString();
    }

    // 11. Sum of numbers at odd indices
    static void task11() {
        System.out.println("Task 11: Sum of numbers");
        int[] a = {2, 4, 6, 8, 1, 3, 5, 7};
        int sum = 0;
        for (int i = 1; i < a.length; i += 2) sum += a[i];
        System.out.println("Array: " + arr(a));
        System.out.println("Sum: " + sum);
    }

    // 12. Count multiples of 3 (user input, 10 integers)
    static void task12() {
        System.out.println("Task 12: count ");
        int[] a = readArray(10);
        int count = 0;
        for (int x : a) if (x % 3 == 0) count++;
        System.out.println("Count: " + count);
    }

    // 13. Find the first matching value
    static void task13() {
        System.out.println("task 13: matching values");
        int[] a = {5, 2, 8, 2, 7, 1, 9, 4};
        System.out.println("Array: " + arr(a));
        System.out.print("Enter value to search: ");
        int v = sc.nextInt();
        int idx = -1;
        for (int i = 0; i < a.length; i++) {
            if (a[i] == v) { idx = i; break; }
        }
        System.out.println(idx == -1 ? "Not found" : "Index: " + idx);
    }

    // 14. Replace values above a limit
    static void task14() {
        System.out.println("Task 14: Replace value");
        int[] a = {4, 12, 7, 20, 3, 15, 8};
        System.out.print("Enter limit: ");
        int limit = sc.nextInt();
        for (int i = 0; i < a.length; i++) if (a[i] > limit) a[i] = limit;
        for (int x : a) System.out.print(x + " ");
        System.out.println();
    }

    // 15. Shopping total
    static void task15() {
        System.out.println("Task 15: Shopping total");
        int[] prices = {10, 20, 15, 5, 25};
        int total = 0;
        for (int p : prices) total += p;
        double avg = (double) total / prices.length;
        System.out.println("Total: " + total + "; average: " + avg);
    }

    // 16. Number of passing scores
    static void task16() {
        System.out.println("task 16: passing scores");
        int[] scores = new int[6];
        System.out.println("Enter 6 scores (0-100):");
        int passed = 0;
        for (int i = 0; i < scores.length; i++) {
            scores[i] = sc.nextInt();
            if (scores[i] >= 60) passed++;
        }
        System.out.println("Passed: " + passed);
    }

    // 17. Doubled array
    static void task17() {
        System.out.println("Task 17: Doubled array");
        int[] a = {1, 3, 5, 2, 4, 6};
        int[] d = new int[a.length];
        for (int i = 0; i < a.length; i++) d[i] = a[i] * 2;
        System.out.println("Original: " + arr(a));
        System.out.println("Doubled:  " + arr(d));
    }

    // 18. Compare two arrays position by position
    static void task18() {
        System.out.println("Task 18: Comparing");
        int[] a = {1, 2, 3, 4, 5, 6};
        int[] b = {1, 8, 3, 9, 5, 0};
        int matches = 0;
        for (int i = 0; i < a.length; i++) if (a[i] == b[i]) matches++;
        System.out.println(arr(a) + " and " + arr(b));
        System.out.println("Matches: " + matches);
    }

    // 19. Sum of each row (3x3)
    static void task19() {
        System.out.println("Task 19: Sum of each row");
        int[][] m = {{1, 2, 3}, {4, 5, 6}, {7, 8, 9}};
        for (int i = 0; i < m.length; i++) {
            int sum = 0;
            for (int j = 0; j < m[i].length; j++) sum += m[i][j];
            System.out.print(sum + (i < m.length - 1 ? ", " : ""));
        }
        System.out.println();
    }

    // 20. Maximum in each row (3x4)
    static void task20() {
        System.out.println("Task 20: Maximum in each row");
        int[][] m = {{2, 8, 3, 1}, {9, 4, 6, 5}, {7, 0, 11, 2}};
        for (int i = 0; i < m.length; i++) {
            int max = m[i][0];
            for (int j = 1; j < m[i].length; j++) if (m[i][j] > max) max = m[i][j];
            System.out.print(max + (i < m.length - 1 ? ", " : ""));
        }
        System.out.println();
    }

    public static void main(String[] args) {
//        task11();
//        task12();
//        task13();
//        task14();
//        task15();
//        task16();
//        task17();
//        task18();
        task19();
        task20();
    }
}