/**
 * UseCase1PalindromeCheckerApp
 * -----------------------------------------
 * Palindrome Checker App
 * Version: 1.0.0
 * -----------------------------------------
 * UC1: Application Entry & Welcome Message
 */

public class UseCase1PalindromeCheckerApp {

    // Application Constants
    private static final String APP_NAME = "Palindrome Checker App";
    private static final String APP_VERSION = "Version 1.0.0";

    /**
     * Main Method - Entry Point of the Application
     * JVM starts execution from here
     */
    public static void main(String[] args) {

        // Display Welcome Message
        System.out.println("=====================================");
        System.out.println(" Welcome to " + APP_NAME);
        System.out.println(" " + APP_VERSION);
        System.out.println("=====================================");

        System.out.println("This application checks whether a given string is a palindrome.");
        System.out.println("More features will be available in upcoming use cases.");
        System.out.println("Application started successfully.");
    }
}