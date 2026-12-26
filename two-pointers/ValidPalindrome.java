// Day 5: Valid Palindrome
// Topic: Strings / Two Pointers
//
// Approach:
// Place one pointer at each end. Skip characters that are not letters or
// digits, compare the remaining characters ignoring case, and move both
// pointers inward. If every pair matches, the string is a palindrome.
//
// Time Complexity: O(n) - each character is visited at most once.
// Space Complexity: O(1) - only two pointers are used.
public class ValidPalindrome {

    public static boolean isPalindrome(String s) {
        int left = 0;
        int right = s.length() - 1;

        while (left < right) {
            while (left < right && !Character.isLetterOrDigit(s.charAt(left))) {
                left++;
            }
            while (left < right && !Character.isLetterOrDigit(s.charAt(right))) {
                right--;
            }
            if (Character.toLowerCase(s.charAt(left))
                    != Character.toLowerCase(s.charAt(right))) {
                return false;
            }
            left++;
            right--;
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isPalindrome("A man, a plan, a canal: Panama")); // true
        System.out.println(isPalindrome("race a car")); // false
        System.out.println(isPalindrome(" ")); // true
    }
}
