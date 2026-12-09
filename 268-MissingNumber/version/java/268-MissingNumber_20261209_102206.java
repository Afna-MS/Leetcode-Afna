// Last updated: 09/12/2026, 10:22:06
1class Solution {
2    public int missingNumber(int[] nums) {
3        int t=0,sum=0,n=nums.length;
4        for(int i=0;i<n;i++){
5        sum += nums[i];
6        }
7        t=n*(n+1)/2;
8        return(t-sum);
9    }
10}
11