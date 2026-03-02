import java.util.Deque;
import java.util.LinkedList;
import java.util.Stack;

public class UseCase13PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "A man a plan a canal Panama"; // Test string
        String normalized = word.replaceAll("\\s+", "").toLowerCase();

        // Stack-based method
        long startStack = System.nanoTime();
        boolean stackResult = stackPalindrome(normalized);
        long endStack = System.nanoTime();

        // Deque-based method
        long startDeque = System.nanoTime();
        boolean dequeResult = dequePalindrome(normalized);
        long endDeque = System.nanoTime();

        // Two-pointer method
        long startTwoPointer = System.nanoTime();
        boolean twoPointerResult = twoPointerPalindrome(normalized);
        long endTwoPointer = System.nanoTime();

        // Print results
        System.out.println("Performance Comparison for: \"" + word + "\"");
        System.out.println("Stack: " + stackResult + " | Time: " + (endStack - startStack) + " ns");
        System.out.println("Deque: " + dequeResult + " | Time: " + (endDeque - startDeque) + " ns");
        System.out.println("Two-Pointer: " + twoPointerResult + " | Time: " + (endTwoPointer - startTwoPointer) + " ns");
    }

    // Stack-based palindrome
    public static boolean stackPalindrome(String s) {
        Stack<Character> stack = new Stack<>();
        for (char c : s.toCharArray()) stack.push(c);
        for (char c : s.toCharArray()) {
            if (c != stack.pop()) return false;
        }
        return true;
    }

    // Deque-based palindrome
    public static boolean dequePalindrome(String s) {
        Deque<Character> deque = new LinkedList<>();
        for (char c : s.toCharArray()) deque.addLast(c);
        while (deque.size() > 1) {
            if (!deque.removeFirst().equals(deque.removeLast())) return false;
        }
        return true;
    }

    // Two-pointer palindrome
    public static boolean twoPointerPalindrome(String s) {
        int start = 0;
        int end = s.length() - 1;
        while (start < end) {
            if (s.charAt(start) != s.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }
}