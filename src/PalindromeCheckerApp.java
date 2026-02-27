import java.util.Scanner;
import java.util.Stack;

public class UseCase5PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Palindrome Checker (UC5: Stack-Based) ---");
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // 1. Initialize the Stack
        // Key Concept: Stack is a LIFO (Last In First Out) data structure
        Stack<Character> stack = new Stack<>();

        // 2. Push characters into stack
        for (int i = 0; i < input.length(); i++) {
            stack.push(input.charAt(i));
        }

        // 3. Pop and compare
        // As we pop, the characters come out in reverse order
        StringBuilder reversedBuilder = new StringBuilder();
        while (!stack.isEmpty()) {
            reversedBuilder.append(stack.pop());
        }

        String reversedString = reversedBuilder.toString();

        // 4. Print result
        System.out.println("Original: " + input);
        System.out.println("Reversed (via Stack): " + reversedString);

        if (input.equalsIgnoreCase(reversedString)) {
            System.out.println("Result: Success! It is a palindrome.");
        } else {
            System.out.println("Result: Fail. It is NOT a palindrome.");
        }

        scanner.close();
    }
}