// Last updated: 10/12/2026, 11:04:44
1class Solution {
2    public int maxProfit(int[] prices) {
3        int min=prices[0];
4        int profit=0;
5        for(int i=0;i<prices.length;i++){
6            min=Math.min(min,prices[i]);
7            profit=Math.max(profit,prices[i]-min);
8        }
9        return profit;
10    }
11}