class Solution {
    public boolean isPossibleDivide(int[] nums, int k) {
        if(nums.length%k!=0) return false;

        Arrays.sort(nums);
        HashMap<Integer,Integer> res=new HashMap<>();
        for(int i=0;i<nums.length;i++){
            res.put(nums[i],res.getOrDefault(nums[i],0)+1);
        }

        for(int r:nums){
            if(res.get(r)==0) continue;
            for (int j = 0; j < k; j++) {
                int required = r + j;
                if (res.getOrDefault(required, 0) == 0) {
                    return false;
                }
                res.put(required, res.get(required) - 1); 
            }
        }
        return true;

    }
}