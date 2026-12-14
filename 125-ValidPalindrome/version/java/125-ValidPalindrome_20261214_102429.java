// Last updated: 14/12/2026, 10:24:29
1class Solution {
2    public boolean isPalindrome(String s) {
3        int i=0;
4        int j=s.length()-1;
5        while(i<j){
6            if(Character.toLowerCase(s.charAt(i))==Character.toLowerCase(s.charAt(j))){
7                i++;
8                j--;
9            }
10            else if(!Character.isLetterOrDigit(s.charAt(i))){
11                i++;
12            }
13            else if(!Character.isLetterOrDigit(s.charAt(j))){
14                j--;
15            }
16            else {
17                return false;
18            }
19        }
20        return true;
21    }
22}