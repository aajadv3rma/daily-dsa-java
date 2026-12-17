/**
 * LeetCode Daily (2026-12-17)
 * Problem: 3872. Longest Arithmetic Sequence After Changing At Most One Element
 * Difficulty: Medium
 * Topics: Array, Enumeration
 * URL: https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/
 */

class Solution {
    public int longestArithmetic(int[] nums) {
        int n = nums.length;
        int[] left = new int[n];
        int[] right = new int[n];

        // Longest arithmetic subarray ending at each index.
        left[0] = 1;
        for (int i = 1; i < n; i++) {
            left[i] = 2;
            if (i >= 2
                    && nums[i] - nums[i - 1] == nums[i - 1] - nums[i - 2]) {
                left[i] = left[i - 1] + 1;
            }
        }

        // Longest arithmetic subarray starting at each index.
        right[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            right[i] = 2;
            if (i + 2 < n
                    && nums[i + 1] - nums[i] == nums[i + 2] - nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            }
        }

        // Replacing an endpoint can extend an existing run by one.
        int answer = Math.max(left[n - 2], right[1]) + 1;

        for (int i = 1; i < n - 1; i++) {
            // Replace nums[i] to extend either neighboring run.
            int bestHere = Math.max(left[i - 1], right[i + 1]) + 1;

            // Join both sides only when the required middle value is integral.
            int gap = nums[i + 1] - nums[i - 1];
            if (gap % 2 == 0) {
                int difference = gap / 2;
                int leftLength = (i > 1
                        && nums[i - 1] - nums[i - 2] == difference)
                        ? left[i - 1] : 1;
                int rightLength = (i + 2 < n
                        && nums[i + 2] - nums[i + 1] == difference)
                        ? right[i + 1] : 1;

                bestHere = Math.max(bestHere, leftLength + 1 + rightLength);
            }

            answer = Math.max(answer, bestHere);
        }

        return answer;
    }
}
