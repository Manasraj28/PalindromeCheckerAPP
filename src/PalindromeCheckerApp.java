import java.util.Scanner;

public class UseCase3PalindromeCheckerApp {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("--- Palindrome Checker (UC3: String Reverse) ---");
        System.out.print("Enter a string to check: ");
        String original = scanner.nextLine();

        // 1. Reverse the string using a loop
        // We initialize an empty string to store the result
        String reversed = "";

        // Loop starts from the last character and moves to the first
        for (int i = original.length() - 1; i >= 0; i--) {
            // Key Concept: String Concatenation (+)
            // Note: Since Strings are immutable, this creates a new object in each iteration
            reversed = reversed + original.charAt(i);
        }

        // 2. Compare original and reversed
        // Key Concept: Using .equals() to compare content, not memory addresses (==)
        boolean isPalindrome = original.equalsIgnoreCase(reversed);

        // 3. Display result
        System.out.println("Original String: " + original);
        System.out.println("Reversed String: " + reversed);

        if (isPalindrome) {
            System.out.println("Result: The string IS a palindrome.");
        } else {
            System.out.println("Result: The string is NOT a palindrome.");
        }

        scanner.close();
    }
}