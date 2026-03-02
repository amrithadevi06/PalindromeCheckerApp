public class UseCase2PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "madam";  // Hardcoded string

        // Check palindrome
        boolean isPalindrome = true;

        int length = word.length();

        // Loop to compare characters from start and end
        for (int i = 0; i < length / 2; i++) {
            if (word.charAt(i) != word.charAt(length - 1 - i)) {
                isPalindrome = false;
                break;
            }
        }

        // Print result
        if (isPalindrome) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is NOT a palindrome.");
        }
    }

}

