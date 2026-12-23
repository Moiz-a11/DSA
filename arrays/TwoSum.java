import java.util.HashMap;
import java.util.Map;

/**
 * Day 1 - Two Sum
 *
 * Problem: Given an array and a target, return indices of two numbers
 * that add up to the target.
 *
 * Approach: Store each visited value with its index in a HashMap.
 * For the current number, check whether (target - current) was seen before.
 *
 * Time Complexity: O(n)
 * Space Complexity: O(n)
 */
public class TwoSum {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> seen = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            int needed = target - nums[i];
            if (seen.containsKey(needed)) {
                return new int[] { seen.get(needed), i };
            }
            seen.put(nums[i], i);
        }

        return new int[] {};
    }

    public static void main(String[] args) {
        int[] result = twoSum(new int[] {2, 7, 11, 15}, 9);
        System.out.println("[" + result[0] + ", " + result[1] + "]");
    }
}
