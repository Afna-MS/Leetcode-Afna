// Last updated: 08/12/2026, 14:30:15
1class Solution {
2    public int thirdMax(int[] arr) {
3        long max=Long.MIN_VALUE;
4        long max2=Long.MIN_VALUE;
5        long max3=Long.MIN_VALUE;
6        for(int i=0;i<arr.length;i++){
7            if(arr[i]>max){
8                max3=max2;
9                max2=max;
10                max=arr[i];
11            }
12            else if(arr[i]>max2 && arr[i]!=max){
13                max3=max2;
14                max2=arr[i];
15            }
16            else if(arr[i]>max3 && arr[i]!=max2 && arr[i]!=max){
17                max3=arr[i];
18            }
19        }
20        if(max3==Long.MIN_VALUE){
21            return (int)max;
22        }
23        else{
24            return (int)max3;
25        }
26    }
27}