class Solution {
    public boolean checkString(String s) {
        for(int i=0;i<s.length()-1;i++){
            char c1=s.charAt(i);
            char c2=s.charAt(i+1);
            if(c1=='b' && c2=='a') return false;
        }
        return true;
    }
}