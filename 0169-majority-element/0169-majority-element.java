class Solution {
    public static int fxn(int nums[],int i,int candidate,int count){
        if(i==nums.length) return candidate;
        if(count==0){
            candidate=nums[i];
            count=1;
        }else if(nums[i]==candidate){
            count++;
        }else{
            count--;
        }
        return fxn(nums,i+1,candidate,count);
    }
    public int majorityElement(int[] nums) {
        return fxn(nums,0,0,0);
    }
}