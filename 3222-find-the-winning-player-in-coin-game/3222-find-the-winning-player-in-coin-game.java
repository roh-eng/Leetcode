class Solution {
    public String winningPlayer(int x, int y) {
    
        int c=Math.min(x,y/4);
        if(c%2!=0){
            return "Alice";
        }
        return  "Bob";
    }
}