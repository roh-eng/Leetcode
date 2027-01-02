class Solution {
    public int secondHighest(String s) {
        HashSet<Integer> hs=new HashSet<>();
        for(int i=0;i<s.length();i++){
            char c=s.charAt(i);
            if(Character.isDigit(c)){
                hs.add(c-'0');
            }
        }
        int[] r=new int[hs.size()];
        int i = 0;
        for (int val : hs) {
            r[i++] = val;
        }
        Arrays.sort(r);
        if(r.length<2) return -1;
        //if(r.length==2) return r[0];
        return r[r.length-2];
    }
}