// Last updated: 14/12/2026, 10:05:57
1class Solution {
2    public int largestAltitude(int[] gain) {
3        int max=0;
4        
5        int ans[]=new int[gain.length+1];
6         ans[0]=0;
7         int total=0;
8         int k=1;
9        for(int i=0;i<gain.length;i++){
10            total+=gain[i];
11            ans[k]=total;
12           
13            max=Math.max(max,ans[k]);
14            k++;
15        }
16        return max;
17    }
18}