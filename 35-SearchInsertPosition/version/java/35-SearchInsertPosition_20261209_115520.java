// Last updated: 09/12/2026, 11:55:20
1class Solution {
2    public int searchInsert(int[] nums, int t) {
3      int l=0,r=nums.length-1;
4      while(l<=r){
5        int mid=(l+r)/2;
6        if(nums[mid]==t){
7            return mid;
8        }
9        else if(nums[mid]<t){
10            l=mid+1;
11        }
12        else{
13            r=mid-1;
14        }
15      }  
16      return l;
17    }
18}