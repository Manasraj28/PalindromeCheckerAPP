import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class UseCase6PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Palindrome Checker (UC6: Stack vs Queue) ---");
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // 1. Initialize Data Structures
        // Stack: LIFO (Last In First Out)
        Stack<Character> stack = new Stack<>();
        // Queue: FIFO (First In First Out) - Using LinkedList as the implementation
        Queue<Character> queue = new LinkedList<>();

        // 2. Enqueue and Push characters
        for (int i = 0; i < input.length(); i++) {
            char c = input.charAt(i);
            stack.push(c);   // Adds to the top
            queue.add(c);    // Adds to the rear (Enqueue)
        }

        boolean isPalindrome = true;

        // 3. Compare Dequeue vs Pop
        // We iterate through the length of the string
        while (!stack.isEmpty()) {
            char fromStack = stack.pop();    // Gets the LAST character added
            char fromQueue = queue.remove(); // Gets the FIRST character added

            // If any pair doesn't match, it's not a palindrome
            if (fromStack != fromQueue) {
                isPalindrome = false;
                break;
            }
        }

        // 4. Print results
        System.out.println("Processing: Stack (LIFO) vs Queue (FIFO)...");
        if (isPalindrome) {
            System.out.println("Result: Success! The string is a palindrome.");
        } else {
            System.out.println("Result: Fail. The string is NOT a palindrome.");
        }

        scanner.close();
    }
}