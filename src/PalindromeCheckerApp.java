import java.util.Scanner;

// Service class responsible only for palindrome logic
class PalindromeChecker {

    // Public method exposed to check palindrome
    public boolean checkPalindrome(String input) {

        // Normalize string (remove spaces & convert to lowercase)
        String normalized = input.replaceAll("\\s+", "").toLowerCase();

        // Convert to character array (Internal Data Structure)
        char[] characters = normalized.toCharArray();

        int left = 0;
        int right = characters.length - 1;

        // Two-pointer comparison
        while (left < right) {
            if (characters[left] != characters[right]) {
                return false;
            }
            left++;
            right--;
        }

        return true;
    }
}

// Main Application Class
public class UseCase11PalindromeCheckerApp {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("===== UC11: Object-Oriented Palindrome Service =====");
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        // Create object of PalindromeChecker (Encapsulation)
        PalindromeChecker checker = new PalindromeChecker();

        boolean result = checker.checkPalindrome(input);

        if (result) {
            System.out.println("Result: The given string is a Palindrome.");
        } else {
            System.out.println("Result: The given string is NOT a Palindrome.");
        }

        scanner.close();
    }
}