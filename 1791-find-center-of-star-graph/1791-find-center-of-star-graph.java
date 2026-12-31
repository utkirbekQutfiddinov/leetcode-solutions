class Solution {
    public int findCenter(int[][] edges) {
        Map<Integer, Integer> occ=new HashMap<>();

        for(int[] edge: edges){
            occ.merge(edge[0],1,Integer::sum);
            occ.merge(edge[1],1,Integer::sum);
        }

        for(int i: occ.keySet()){
            if(occ.get(i)>1) return i;
        }
        return 0;
    }
}