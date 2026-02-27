public class UseCase2PalindromeCheckerApp {

    public static void main(String[] args) {

        // Hardcoded string
        String word = "madam";

        // Reverse the string manually
        String reversed = "";
        for (int i = word.length() - 1; i >= 0; i--) {
            reversed += word.charAt(i);
        }

        // Check if the word is a palindrome
        if (word.equals(reversed)) {
            System.out.println("The hardcoded string \"" + word + "\" is a Palindrome.");
        } else {
            System.out.println("The hardcoded string \"" + word + "\" is NOT a Palindrome.");
        }
    }
}