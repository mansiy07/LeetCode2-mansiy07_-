// class Solution {
//     int dp[][][];
//     String s;
//     public int fxn(int i,int diff,int tight){
//         if(i==s.length()) return diff;
//         if(dp[i][diff][tight]!=-1) return dp[i][diff][tight];
//         int limit=(tight==1)?s.charAt(i)-'0':9;
//         int ans=0;
//         for(int d=0;d<=limit;d++){
//             if(d==3 || d==4 || d==7) continue;
//             int newDiff=diff;
//             if(d==2 || d==5 || d==6 || d==9) newDiff=1;
//             int newTight=(tight==1 && d==limit)?1:0;
//             ans+=fxn(i+1,newDiff,newTight);
//         }
//         return dp[i][diff][tight]=ans;
//     }
//     public int rotatedDigits(int n) {
//         s=String.valueOf(n);
//         dp=new int[s.length()][2][2];
//         for(int i=0;i<s.length();i++){
//             for(int j=0;j<2;j++){
//                 Arrays.fill(dp[i][j],-1);
//             }
//         }
//         return fxn(0,0,1);
//     }
// }


// Tabi


class Solution {
    public int rotatedDigits(int n) {
        String s=String.valueOf(n);
        int len=s.length();
        int dp[][][]=new int[len+1][2][2];
        dp[len][0][0]=0;
        dp[len][0][1]=0;
        dp[len][1][0]=1;
        dp[len][1][1]=1;
        for(int i=len-1;i>=0;i--){
            for(int diff=0;diff<2;diff++){
                for(int tight=0;tight<2;tight++){
                    int limit=(tight==1)?s.charAt(i)-'0':9;
                    int ans=0;
                    for(int d=0;d<=limit;d++){
                        if(d==3 || d==4 || d==7) continue;
                        int newDiff=diff;
                        if(d==2 || d==5 || d==6 || d==9) newDiff=1;
                        int newTight=(tight==1 && d==limit)?1:0;
                        ans+=dp[i+1][newDiff][newTight];
                    }
                    dp[i][diff][tight]=ans;
                }
            }
        }
        return dp[0][0][1];
    }
}
