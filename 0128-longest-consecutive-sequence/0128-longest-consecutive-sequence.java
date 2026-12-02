class Solution {
    public int longestConsecutive(int[] nums) {
        int ml=0;
        HashSet<Integer> s=new HashSet<>();
        for(int i=0;i<nums.length;i++){
            s.add(nums[i]);
        }
        
        for( int x : s){
            
            if(!s.contains(x-1)){
                int l=1;
                while(s.contains(x+l)){
                l++;
                }
            
            ml=Math.max(ml,l);
        }}
        return ml;
    }
}