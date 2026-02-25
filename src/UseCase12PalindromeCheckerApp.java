public class UseCase12PalindromeCheckerApp {

    public static void main(String[] args) {

        String word = "level";

        // Choose strategy dynamically
        PalindromeStrategy strategy = new StackStrategy(); // Can be swapped with another strategy

        // Check palindrome
        if (strategy.isPalindrome(word)) {
            System.out.println(word + " is a Palindrome");
        } else {
            System.out.println(word + " is NOT a Palindrome");
        }
    }
}