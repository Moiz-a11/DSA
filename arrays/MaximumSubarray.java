/**
 * Day 2 - Maximum Subarray
 *
 * Problem: Given an integer array nums, find the contiguous subarray
 * (containing at least one number) which has the largest sum and return
 * its sum.
 *
 * Example: nums = [-2, 1, -3, 4, -1, 2, 1, -5, 4] -> 6
 *          (subarray [4, -1, 2, 1] has the largest sum = 6)
 *
 * Approach (Kadane's Algorithm):
 * Walk through the array keeping two values:
 *   - currentSum: best sum of a subarray ending at the current index.
 *   - maxSum:     best sum seen anywhere so far.
 * At each element, either extend the previous subarray by adding the
 * current number, or start a fresh subarray at the current number,
 * whichever gives the larger sum. If currentSum becomes negative it
 * can never help a future subarray, so the "start fresh" choice wins
 * automatically through Math.max.
 *
 * Time Complexity: O(n) - single pass over the array.
 * Space Complexity: O(1) - only two variables are used.
 */
public class MaximumSubarray {
    public static int maxSubArray(int[] nums) {
        int currentSum = nums[0];
        int maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            // Extend the previous subarray or start a new one here.
            currentSum = Math.max(nums[i], currentSum + nums[i]);
            maxSum = Math.max(maxSum, currentSum);
        }

        return maxSum;
    }

    public static void main(String[] args) {
        System.out.println(maxSubArray(new int[] {-2, 1, -3, 4, -1, 2, 1, -5, 4})); // 6
        System.out.println(maxSubArray(new int[] {1}));                               // 1
        System.out.println(maxSubArray(new int[] {5, 4, -1, 7, 8}));                  // 23
        System.out.println(maxSubArray(new int[] {-3, -1, -2}));                      // -1
    }
}
