import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

public class UseCase7PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Palindrome Checker (UC7: Deque-Based) ---");
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // 1. Initialize the Deque
        // Key Concept: Deque allows insertion/deletion from both ends
        Deque<Character> deque = new ArrayDeque<>();

        // 2. Insert characters into deque
        for (int i = 0; i < input.length(); i++) {
            deque.addLast(input.charAt(i));
        }

        boolean isPalindrome = true;

        // 3. Remove first & last and compare
        // We continue as long as there is more than 1 character to compare
        while (deque.size() > 1) {
            char first = deque.removeFirst();
            char last = deque.removeLast();

            if (first != last) {
                isPalindrome = false;
                break;
            }
        }

        // 4. Print result
        System.out.println("Processing: Comparing Front and Rear via Deque...");
        if (isPalindrome) {
            System.out.println("Result: '" + input + "' is a palindrome.");
        } else {
            System.out.println("Result: '" + input + "' is NOT a palindrome.");
        }

        scanner.close();
    }
}