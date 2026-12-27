// Day 6: Longest Substring Without Repeating Characters
// Topic: Strings / Sliding Window / HashMap
//
// Approach:
// Keep a sliding window [left, right] that never contains a duplicate.
// A HashMap remembers the last index where each character was seen. When
// the character at right was already seen inside the current window, move
// left to just after that previous occurrence. Track the largest window
// size seen along the way.
//
// Time Complexity: O(n) - each character enters and leaves the window once.
// Space Complexity: O(min(n, alphabet)) - the map stores last-seen indices.
import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithoutRepeatingCharacters {

    public static int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> lastSeen = new HashMap<>();
        int left = 0;
        int best = 0;

        for (int right = 0; right < s.length(); right++) {
            char c = s.charAt(right);
            if (lastSeen.containsKey(c) && lastSeen.get(c) >= left) {
                left = lastSeen.get(c) + 1;
            }
            lastSeen.put(c, right);
            best = Math.max(best, right - left + 1);
        }
        return best;
    }

    public static void main(String[] args) {
        System.out.println(lengthOfLongestSubstring("abcabcbb")); // 3 ("abc")
        System.out.println(lengthOfLongestSubstring("bbbbb"));    // 1 ("b")
        System.out.println(lengthOfLongestSubstring("pwwkew"));   // 3 ("wke")
        System.out.println(lengthOfLongestSubstring(""));         // 0
    }
}
