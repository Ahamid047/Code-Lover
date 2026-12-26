class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer>list = new ArrayList<>();
        int n = bulbs.size();
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0; i<n; i++){
            map.put(bulbs.get(i), map.getOrDefault(bulbs.get(i),0)+1);
        }
        for(Map.Entry<Integer, Integer> entry : map.entrySet()){
            if(entry.getValue()%2 != 0){
                list.add(entry.getKey());
            }
        }
        Collections.sort(list);
        return list;
    }
}