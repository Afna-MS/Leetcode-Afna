// Last updated: 09/12/2026, 11:13:21
1import java.util.*;
2class Solution {
3    public void merge(int[] nums1, int m, int[] nums2, int n) {
4        for(int i=m,j=0;j<n;i++,j++){
5            nums1[i]=nums2[j];
6        }
7        Arrays.sort(nums1);
8    }
9}
10