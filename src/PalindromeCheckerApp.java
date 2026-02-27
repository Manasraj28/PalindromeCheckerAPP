import java.util.*;

public class UseCase13PalindromeCheckerApp {

    // -----------------------------
    // Algorithm 1: Two-Pointer Method
    // -----------------------------
    public static boolean twoPointerCheck(String input) {
        String normalized = input.replaceAll("\\s+", "").toLowerCase();
        int left = 0;
        int right = normalized.length() - 1;

        while (left < right) {
            if (normalized.charAt(left) != normalized.charAt(right)) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    // -----------------------------
    // Algorithm 2: Stack Method
    // -----------------------------
    public static boolean stackCheck(String input) {
        String normalized = input.replaceAll("\\s+", "").toLowerCase();
        Stack<Character> stack = new Stack<>();

        for (char ch : normalized.toCharArray()) {
            stack.push(ch);
        }

        for (char ch : normalized.toCharArray()) {
            if (ch != stack.pop()) {
                return false;
            }
        }
        return true;
    }

    // -----------------------------
    // Algorithm 3: Recursive Method
    // -----------------------------
    public static boolean recursiveCheck(String str) {
        String normalized = str.replaceAll("\\s+", "").toLowerCase();
        return recursiveHelper(normalized, 0, normalized.length() - 1);
    }

    private static boolean recursiveHelper(String str, int start, int end) {
        if (start >= end) {
            return true;
        }
        if (str.charAt(start) != str.charAt(end)) {
            return false;
        }
        return recursiveHelper(str, start + 1, end - 1);
    }

    // -----------------------------
    // Main Method
    // -----------------------------
    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== UC13: Palindrome Algorithm Performance Comparison =====");
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Two Pointer Timing
        long start1 = System.nanoTime();
        boolean result1 = twoPointerCheck(input);
        long end1 = System.nanoTime();

        // Stack Timing
        long start2 = System.nanoTime();
        boolean result2 = stackCheck(input);
        long end2 = System.nanoTime();

        // Recursive Timing
        long start3 = System.nanoTime();
        boolean result3 = recursiveCheck(input);
        long end3 = System.nanoTime();

        System.out.println("\n===== Results =====");
        System.out.println("Two-Pointer Result: " + result1 +
                " | Time: " + (end1 - start1) + " ns");

        System.out.println("Stack Result: " + result2 +
                " | Time: " + (end2 - start2) + " ns");

        System.out.println("Recursive Result: " + result3 +
                " | Time: " + (end3 - start3) + " ns");

        scanner.close();
    }
}