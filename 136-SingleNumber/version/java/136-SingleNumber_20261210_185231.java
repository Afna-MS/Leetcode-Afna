// Last updated: 10/12/2026, 18:52:31
1import java.util.Arrays;
2
3class Solution {
4    public int singleNumber(int[] nums) {
5        Arrays.sort(nums);
6        for (int i = 0; i < nums.length - 1; i += 2) {
7            if (nums[i] != nums[i + 1])
8                return nums[i];
9        }
10
11        return nums[nums.length - 1];
12    }
13}
14