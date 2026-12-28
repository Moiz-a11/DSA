// Day 8: Binary Search
// Topic: Binary Search
//
// Problem: Given a sorted array nums and a target, return the index of
// target if it exists, otherwise return -1. The solution must run in
// O(log n) time.
//
// Example: nums = [-1, 0, 3, 5, 9, 12], target = 9  -> 4
//          nums = [-1, 0, 3, 5, 9, 12], target = 2  -> -1
//
// Approach (halve the search space):
// Keep left and right bounds around the part of the array that can still
// contain the target. Compare the middle element with the target: if it
// matches, return its index; if it is smaller, the target can only be in
// the right half; if it is larger, only in the left half. Each step throws
// away half the remaining elements, so the search finishes in log n steps.
// The mid index is computed as left + (right - left) / 2 to avoid overflow.
//
// Time Complexity: O(log n) - the search space halves every step.
// Space Complexity: O(1) - only a few index variables.
public class BinarySearch {
    public static int search(int[] nums, int target) {
        int left = 0;
        int right = nums.length - 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] == target) {
                return mid;
            } else if (nums[mid] < target) {
                left = mid + 1;
            } else {
                right = mid - 1;
            }
        }

        return -1;
    }

    public static void main(String[] args) {
        int[] nums = {-1, 0, 3, 5, 9, 12};
        System.out.println(search(nums, 9));  // 4
        System.out.println(search(nums, 2));  // -1
        System.out.println(search(nums, -1)); // 0
        System.out.println(search(nums, 12)); // 5
    }
}
