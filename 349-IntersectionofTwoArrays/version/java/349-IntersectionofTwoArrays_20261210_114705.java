// Last updated: 10/12/2026, 11:47:05
1class Solution {
2    public int[] intersection(int[] nums1, int[] nums2) {
3        Set<Integer>set1=new HashSet<>();
4        for(int i:nums1){
5            set1.add(i);
6        }
7        Set<Integer>set2=new HashSet<>();
8        for(int i:nums2){
9            if(set1.contains(i))
10            set2.add(i);
11        }
12        int[] arr=new int[set2.size()];
13        int i=0;
14        for(int num:set2){
15            arr[i]=num;
16            i++;
17        }
18        return arr;
19    }
20}