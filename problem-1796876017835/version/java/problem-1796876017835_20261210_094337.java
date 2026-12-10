// Last updated: 10/12/2026, 09:43:37
1class Solution {
2    public int climbStairs(int n) {
3        if(n<=3) return n;
4        int n1=3,n2=2,curr=0;
5        for(int i=4;i<=n;i++){
6            curr=n1+n2;
7            n2=n1;
8            n1=curr;
9        }
10        
11        return curr;
12    }
13}