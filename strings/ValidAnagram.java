/**
 * Day 4 - Valid Anagram
 *
 * Problem: Given two strings s and t, return true if t is an anagram
 * of s, and false otherwise. An anagram uses exactly the same letters
 * with the same frequencies, just possibly in a different order.
 *
 * Example: s = "anagram", t = "nagaram" -> true
 *          s = "rat", t = "car" -> false
 *
 * Approach (frequency counting):
 * If the lengths differ, the strings can never be anagrams. Otherwise,
 * count how often each lowercase letter appears in s using a fixed-size
 * array of 26 counters, then walk through t decrementing the counter
 * for each letter. If any counter goes negative, t uses a letter more
 * times than s provides, so it is not an anagram. If we finish t
 * without a negative counter, every letter matched exactly.
 *
 * Time Complexity: O(n) - one pass over each string.
 * Space Complexity: O(1) - a fixed array of 26 counters.
 */
public class ValidAnagram {
    public static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) {
            return false;
        }

        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }
        for (int i = 0; i < t.length(); i++) {
            count[t.charAt(i) - 'a']--;
            if (count[t.charAt(i) - 'a'] < 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        System.out.println(isAnagram("anagram", "nagaram")); // true
        System.out.println(isAnagram("rat", "car"));         // false
        System.out.println(isAnagram("listen", "silent"));   // true
    }
}
