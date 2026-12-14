// Last updated: 14/12/2026, 09:29:27
1class Solution {
2    public int pivotIndex(int[] nums) {
3        int t=0;
4        for(int i=0;i<nums.length;i++){
5            t += nums[i];
6        }
7        int ls=0;
8        for(int i=0;i<nums.length;i++){
9            t -= nums[i];
10            if(ls==t) return i;
11            ls += nums[i];
12        }
13        return -1;
14    }
15}