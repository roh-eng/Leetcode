class Solution {
    public int minStartValue(int[] nums) {
        int sum=0;
        for(int i=1;i<nums.length;i++){
            nums[i]=nums[i-1]+nums[i];
            
        }
        int r=Integer.MAX_VALUE;
        for(int i:nums){
            r=Math.min(i,r);
        }
        return Math.max(1,1-r);
    }
}