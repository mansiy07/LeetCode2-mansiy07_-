// class Solution {
//     public int longestCommonSubsequence(String text1, String text2) {
//         int n=text1.length(),m=text2.length();
//         int dp[][]=new int[n][m];
//         for (int[] row : dp)
//             Arrays.fill(row, -1);
//         return solve(0,0,text1,text2,dp);
//     }
//     public int solve(int i,int j,String s1,String s2,int dp[][]) {
//         if(i==s1.length() || j==s2.length())
//             return 0;
//         if (dp[i][j]!=-1)
//             return dp[i][j];
//         if (s1.charAt(i)==s2.charAt(j))
//             return dp[i][j]=1+solve(i+1,j+1,s1,s2,dp);
//         return dp[i][j] = Math.max(
//             solve(i+1,j,s1,s2,dp),
//             solve(i,j+1,s1,s2,dp)
//         );
//     }
// }


//Tabulation 
class Solution {
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length(), m = text2.length();
        int[] dp = new int[m + 1];
        for (int i = 1; i <= n; i++) {
            int prev = 0;
            for (int j = 1; j <= m; j++) {
                int temp = dp[j];
                if (text1.charAt(i - 1) == text2.charAt(j - 1))
                    dp[j] = 1 + prev;
                else
                    dp[j] = Math.max(dp[j], dp[j - 1]);
                prev = temp;
            }
        }
        return dp[m];
    }
}