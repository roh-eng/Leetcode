class Solution {
    public int minSwaps(String s) {
        int b=0;
        int op=0;
        for(int i=0;i<s.length();i++)
        {
            char c=s.charAt(i);
            if(c=='['){
                b++;
            }else if(b>0){
                b--;
            }else{
                op++;
            }
        }
        return (op+1)/2;
    }
}



