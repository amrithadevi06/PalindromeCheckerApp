public class UseCase11PalindromeCheckerApp {

    public static void main(String[] args) {
        String word = "Deed"; // Hardcoded string

        // Create PalindromeChecker object
        PalindromeChecker checker = new PalindromeChecker();

        // Check if palindrome
        if (checker.checkPalindrome(word)) {
            System.out.println("\"" + word + "\" is a palindrome.");
        } else {
            System.out.println("\"" + word + "\" is NOT a palindrome.");
        }
    }
}

// Encapsulated Palindrome Service
class PalindromeChecker {

    // Method to check palindrome (case-insensitive)
    public boolean checkPalindrome(String word) {
        if (word == null || word.length() == 0) return false;

        String normalized = word.toLowerCase(); // case-insensitive
        int start = 0;
        int end = normalized.length() - 1;

        while (start < end) {
            if (normalized.charAt(start) != normalized.charAt(end)) {
                return false;
            }
            start++;
            end--;
        }
        return true;
    }
}