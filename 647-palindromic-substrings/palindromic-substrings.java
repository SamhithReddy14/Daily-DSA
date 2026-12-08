class Solution {
    public int countSubstrings(String s) {
        int n = s.length() ;
        int count = 0 ;
        if(n == 1) return 1 ;
        for(int i=0 ; i<n ; i++) {
            for(int j=i ; j<n ; j++) {
                if(palindrome(i,j,s)) {
                    count++;
                }
            }
        }
        return count ;
    }
    public boolean palindrome(int i , int j , String s) {
        while(i<=j) {
            if(s.charAt(i) != s.charAt(j)) return false ;
            i++;
            j--;
        }
        return true ;
    }
}