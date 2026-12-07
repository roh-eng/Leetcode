class Solution {
    public int minimizedStringLength(String s) {
        // char[] sa=String.toCharArray(s);
        Set<Character> se=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(!se.contains(c)){
                se.add(c);
            }
        }
        return se.size();
    }
}