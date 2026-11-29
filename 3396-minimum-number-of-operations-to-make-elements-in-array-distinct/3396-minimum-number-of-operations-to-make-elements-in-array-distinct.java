class Solution {
    public int minimumOperations(int[] nums) {
        int start=0;
        int op=0;
        while(start<nums.length){
            HashSet<Integer> set=new HashSet<>();
            boolean dup=false;
            for(int i=start;i<nums.length;i++)
            {
                if(set.contains(nums[i])){
                    dup=true;
                    break;
                }
                set.add(nums[i]);
            }
            if(!dup){
                return op;
            }
            
            op++;
            start+=3;
        }
        return op;
    }
}