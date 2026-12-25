class Solution {
    public int minOperations(String s1, String s2, int x) {
        int n = s1.length() ;
        List<Integer> list = new ArrayList<>() ;
        for(int i=0 ; i<n ; i++) {
            if(s1.charAt(i) != s2.charAt(i)) {
                list.add(i);
            }
        }
        if(list.size()%2 != 0 )  return -1 ;
        if(list.size() == 0 ) return 0 ;
        int dp[] = new int[list.size()+1];
        dp[0]=0;
        dp[1]=x;
        for (int i = 2; i <= list.size(); i++) {
            int a = dp[i - 1] + x;
            int b = dp[i - 2] + 2 * (list.get(i - 1) - list.get(i - 2));
            dp[i] = Math.min(a, b);
        }
        return dp[list.size()]/2;
    }
}