public class UseCase4PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "radar";  // Hardcoded string to check
        char[] chars = word.toCharArray(); // Convert string to character array
        boolean isPalindrome = true;

        int start = 0;
        int end = chars.length - 1;

        // Two-pointer comparison
        while (start < end) {
            if (chars[start] != chars[end]) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        // Print result
        if (isPalindrome) {
            System.out.println(word + " is a palindrome.");
        } else {
            System.out.println(word + " is NOT a palindrome.");
        }
    }

}