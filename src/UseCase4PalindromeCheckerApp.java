/**
 * UseCase4PalindromeCheckerApp
 * -----------------------------------------
 * Palindrome Checker App
 * Version: 1.0.0
 * -----------------------------------------
 * UC4: Character Array Based Palindrome Check
 */

public class UseCase4PalindromeCheckerApp {

    public static void main(String[] args) {

        // Original string
        String input = "radar";

        // Convert String to character array
        char[] characters = input.toCharArray();

        // Two-pointer variables
        int start = 0;
        int end = characters.length - 1;

        // Flag to track palindrome status
        boolean isPalindrome = true;

        // Two-pointer comparison
        while (start < end) {
            if (characters[start] != characters[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        // Display result
        if (isPalindrome) {
            System.out.println("The string \"" + input + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + input + "\" is NOT a Palindrome.");
        }

        System.out.println("Application executed successfully.");
    }
}
