# 3872. Longest Arithmetic Sequence After Changing At Most One Element

- **Date:** 2026-12-17
- **Source:** [LeetCode Daily](https://leetcode.com/problems/longest-arithmetic-sequence-after-changing-at-most-one-element/)
- **Difficulty:** Medium
- **Topics:** Array, Enumeration

## Problem Statement

You are given an integer array nums.

A subarray is arithmetic if the difference between consecutive elements in the subarray is constant.

You can replace at most one element in nums with any integer. Then, you select an arithmetic subarray from nums.

Return an integer denoting the maximum length of the arithmetic subarray you can select.

## Examples

**Example 1**

- Input: `nums = [9,7,5,10,1]`
- Output: `5`
- Explanation: Replace `nums[3] = 10` with `3` to obtain `[9,7,5,3,1]`, whose common difference is `-2`.

**Example 2**

- Input: `nums = [1,2,6,7]`
- Output: `3`
- Explanation: Replace `nums[0] = 1` with `-2` to obtain `[-2,2,6,7]`. The subarray `[-2,2,6]` has common difference `4`.

## Constraints

- `4 <= nums.length <= 10^5`
- `1 <= nums[i] <= 10^5`

## Approach: Prefix and Suffix Lengths

Build two arrays:

- `left[i]`: length of the longest arithmetic subarray ending at index `i`.
- `right[i]`: length of the longest arithmetic subarray starting at index `i`.

Each pair of adjacent values is arithmetic, so lengths start at 2 (with length 1 at the outer endpoints). Extend a length when the next adjacent difference matches the previous one.

Changing the first or last element can extend the best run next to that endpoint by one. For each interior index `i`, consider three possibilities:

1. Replace `nums[i]` to extend the left run by one.
2. Replace `nums[i]` to extend the right run by one.
3. Join both runs. This is possible only if `nums[i + 1] - nums[i - 1]` is even. The replacement must be the midpoint, and both neighboring runs can be retained only when their common difference equals that midpoint difference.

The third case uses a single element from a side when that side's existing run has a different difference. This avoids incorrectly joining incompatible runs.

## Complexity

- **Time Complexity:** `O(n)` — two linear preprocessing passes and one pass over replacement positions.
- **Space Complexity:** `O(n)` — the `left` and `right` arrays.
