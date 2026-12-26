class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> ls = new ArrayList<>();
        Map<Integer,Integer> mp = new HashMap<>();
        for(int i : bulbs){
            mp.put(i,mp.getOrDefault(i,0)+1);
        } 

        for(Map.Entry<Integer,Integer> e : mp.entrySet()){
        if(e.getValue() % 2 != 0)
        ls.add(e.getKey());
        }
        Collections.sort(ls);
        return ls;
    }
}