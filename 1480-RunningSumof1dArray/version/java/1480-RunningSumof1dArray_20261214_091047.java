// Last updated: 14/12/2026, 09:10:47
1class Solution {
2    public int[] runningSum(int[] nums) {
3        int t=0;
4        for(int i=0;i<nums.length;i++){
5            t+=nums[i];
6            nums[i]=t;
7        }
8        return nums;
9    }
10}