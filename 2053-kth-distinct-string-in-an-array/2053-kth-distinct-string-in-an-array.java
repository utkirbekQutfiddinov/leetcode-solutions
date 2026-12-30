class Solution {
    public String kthDistinct(String[] arr, int k) {
        LinkedHashMap<String, Integer> map=new LinkedHashMap<>();
        
        
        for(String s: arr){
            int count = map.getOrDefault(s,0);
            map.put(s,count+1);
        }
        
        for(Map.Entry<String,Integer> en: map.entrySet()){
            if(en.getValue()==1){
                k--;
                if(k==0)
                    return en.getKey();
            }
        }
        return "";
    }
}