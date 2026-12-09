class Solution {
    public static int fxn(String s,int i,int j){
        if(i>=j) return 0;
        return (s.charAt(i)-'0')+fxn(s,i+1,j);
    }
    public int countSymmetricIntegers(int low,int high) {
        int count=0;
        for(int i=low;i<=high;i++){
            String s=String.valueOf(i);
            int n=s.length();
            if(n%2!=0) continue;
            int mid=n/2;
            int sum1=fxn(s,0,mid);
            int sum2=fxn(s,mid,n);
            if(sum1==sum2) count++;
        }
        return count;
    }
}