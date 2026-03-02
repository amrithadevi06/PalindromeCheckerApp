public class UseCase10PalindromeCheckerApp {

    public static void main(String[] args) {
        String word = "A man a plan a canal Panama"; // Hardcoded string

        // Normalize: remove spaces and convert to lowercase
        String normalized = word.replaceAll("\\s+", "").toLowerCase();

        boolean isPalindrome = true;
        int start = 0;
        int end = normalized.length() - 1;

        // Two-pointer comparison
        while (start < end) {
            if (normalized.charAt(start) != normalized.charAt(end)) {
                isPalindrome = false;
                break;
            }
            start++;
            end--;
        }

        // Print result
        if (isPalindrome) {
            System.out.println("\"" + word + "\" is a palindrome (case & space ignored).");
        } else {
            System.out.println("\"" + word + "\" is NOT a palindrome (case & space ignored).");
        }
    }
}