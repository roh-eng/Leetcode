class Solution {
    
    public int[] answerQueries(int[] nums, int[] queries) {
        Arrays.sort(nums);
        int []nums_sol=new int[nums.length];
        int sum=0;
        for(int k=0;k<nums.length;k++){
            nums_sol[k]=sum+nums[k];    
            sum+=nums[k];
        }
        
        int res[]=new int[queries.length];
        for(int i=0;i<queries.length;i++){
            int l=0;
            for(int j=0;j<nums_sol.length;j++){
                if(nums_sol[j] <= queries[i]){
                    res[i]++;
                }
                l++;
                
            }
        }
        return res;
    }
}