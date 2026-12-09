// Last updated: 09/12/2026, 10:58:54
1class Solution {
2    public int missingNumber(int[] nums) {
3        int n=nums.length;
4        int sum=n*(n+1)/2;
5        for(int i=0;i<n;i++){
6        sum -= nums[i];
7        }
8        
9        return(sum);
10    }
11}
12