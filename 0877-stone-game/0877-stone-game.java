// class Solution {
//     public static int fxn(int piles[],int i,int j,int dp[][]){
//         if(i==j) return piles[i];
//         if(dp[i][j]!=-1) return dp[i][j];
//         int left=piles[i]-fxn(piles,i+1,j,dp);
//         int right=piles[j]-fxn(piles,i,j-1,dp);
//         return dp[i][j]=Math.max(left,right);
//     }
//     public boolean stoneGame(int[] piles) {
//         int n=piles.length;
//         int dp[][]=new int[n][n];
//         for(int i=0;i<n;i++){
//             Arrays.fill(dp[i],-1);
//         }
//         return fxn(piles,0,n-1,dp)>0;
//     }
// }


// Tabu


class Solution {
    public boolean stoneGame(int[] piles) {
        int n=piles.length;
        int dp[][]=new int[n][n];
        for(int i=0;i<n;i++){
            dp[i][i]=piles[i];
        }
        for(int len=2;len<=n;len++){
            for(int i=0;i+len<=n;i++){
                int j=i+len-1;
                int left=piles[i]-dp[i+1][j];
                int right=piles[j]-dp[i][j-1];
                dp[i][j]=Math.max(left,right);
            }
        }
        return dp[0][n-1]>0;
    }
}
