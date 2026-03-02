import java.util.Deque;
import java.util.LinkedList;
import java.util.Stack;

// Main class
public class UseCase12PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "Racecar"; // Hardcoded input

        // Choose strategy dynamically
        PalindromeStrategy strategy;

        // Example: Using Stack strategy
        strategy = new StackStrategy();
        checkAndPrint(word, strategy);

        // Example: Using Deque strategy
        strategy = new DequeStrategy();
        checkAndPrint(word, strategy);
    }

    // Helper method to use a strategy
    private static void checkAndPrint(String word, PalindromeStrategy strategy) {
        if (strategy.isPalindrome(word)) {
            System.out.println("\"" + word + "\" is a palindrome using " + strategy.getClass().getSimpleName());
        } else {
            System.out.println("\"" + word + "\" is NOT a palindrome using " + strategy.getClass().getSimpleName());
        }
    }
}

// Strategy interface
interface PalindromeStrategy {
    boolean isPalindrome(String word);
}

// Stack-based strategy (LIFO)
class StackStrategy implements PalindromeStrategy {

    @Override
    public boolean isPalindrome(String word) {
        Stack<Character> stack = new Stack<>();
        String normalized = word.toLowerCase();

        for (int i = 0; i < normalized.length(); i++) {
            stack.push(normalized.charAt(i));
        }

        for (int i = 0; i < normalized.length(); i++) {
            if (normalized.charAt(i) != stack.pop()) {
                return false;
            }
        }
        return true;
    }
}

// Deque-based strategy (optimized)
class DequeStrategy implements PalindromeStrategy {

    @Override
    public boolean isPalindrome(String word) {
        String normalized = word.toLowerCase();
        Deque<Character> deque = new LinkedList<>();

        for (int i = 0; i < normalized.length(); i++) {
            deque.addLast(normalized.charAt(i));
        }

        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) {
                return false;
            }
        }
        return true;
    }
}