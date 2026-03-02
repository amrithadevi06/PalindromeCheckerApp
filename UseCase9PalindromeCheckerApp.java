public class UseCase9PalindromeCheckerApp {

    // Recursive function to check palindrome
    public static boolean isPalindrome(String word, int start, int end) {
        // Base condition: if start >= end, all characters matched
        if (start >= end) {
            return true;
        }

        // If characters at start and end do not match
        if (word.charAt(start) != word.charAt(end)) {
            return false;
        }

        // Recurse for inner substring
        return isPalindrome(word, start + 1, end - 1);
    }

    public static void main(String[] args) {
        String word = "radar"; // Hardcoded string

        if (isPalindrome(word, 0, word.length() - 1)) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is NOT a palindrome.");
        }
    }
}