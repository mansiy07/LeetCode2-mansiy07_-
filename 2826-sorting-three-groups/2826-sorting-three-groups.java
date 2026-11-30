
class Solution{
    public int minimumOperations(List<Integer> nums){
        int[] dp=new int[4];
        for(int num:nums){
            int a=dp[1],b=dp[2],c=dp[3];
            dp[1]=a+(num==1?0:1);
            dp[2]=Math.min(a,b)+(num==2?0:1);
            dp[3]=Math.min(a,Math.min(b,c))+(num==3?0:1);
        }
        return Math.min(dp[1],Math.min(dp[2],dp[3]));
    }
}
