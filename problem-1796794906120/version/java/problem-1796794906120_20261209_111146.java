// Last updated: 09/12/2026, 11:11:46
1import java.util.*;
2class Solution {
3    public void merge(int[] nums1, int m, int[] nums2, int n) {
4        int[] nums3 = new int[m + n];
5        for (int i = 0; i < m; i++) nums3[i] = nums1[i];
6        for (int j = 0; j < n; j++) nums3[m + j] = nums2[j];
7        Arrays.sort(nums3);
8        for (int k = 0; k < m + n; k++) {
9            nums1[k] = nums3[k];
10        }
11    }
12}
13