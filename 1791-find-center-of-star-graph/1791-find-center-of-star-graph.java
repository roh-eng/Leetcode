class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> hs=new HashMap<>();
        for(int i=0;i<edges.length;i++){
            for(int j=0;j<edges[i].length;j++){
                hs.put(edges[i][j],hs.getOrDefault(edges[i][j],0)+1);
            }
        }
        for(Map.Entry<Integer,Integer> entry:hs.entrySet()){
            int key=entry.getKey();
            int value=entry.getValue();
            if(value==edges.length){
                return key;
            }
        }
        return 0;
    }
}