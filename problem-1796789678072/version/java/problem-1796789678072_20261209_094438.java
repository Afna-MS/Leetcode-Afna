// Last updated: 09/12/2026, 09:44:38
1class Solution {
2    public boolean containsDuplicate(int[] nums) {
3        Arrays.sort(nums);
4        for(int i=1;i<nums.length;i++){
5            if(nums[i]==nums[i-1])
6            return true;
7        }
8        return false;
9    }
10}