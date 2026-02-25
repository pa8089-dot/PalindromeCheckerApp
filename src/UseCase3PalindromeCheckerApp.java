/**
 * UseCase3PalindromeCheckerApp
 * -----------------------------------------
 * Palindrome Checker App
 * Version: 1.0.0
 * -----------------------------------------
 * UC3: Palindrome Check Using String Reverse
 */

public class UseCase3PalindromeCheckerApp {

    public static void main(String[] args) {

        // Original string
        String original = "level";

        // Variable to store reversed string
        String reversed = "";

        // Reverse the string using for loop
        for (int i = original.length() - 1; i >= 0; i--) {
            reversed = reversed + original.charAt(i);
        }

        // Compare original and reversed string using equals()
        if (original.equals(reversed)) {
            System.out.println("The string \"" + original + "\" is a Palindrome.");
        } else {
            System.out.println("The string \"" + original + "\" is NOT a Palindrome.");
        }

        System.out.println("Application executed successfully.");
    }
}
