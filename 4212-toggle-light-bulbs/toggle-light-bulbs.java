class Solution {
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        List<Integer> list = new ArrayList<>() ;
        HashMap<Integer,Integer> hm = new HashMap<>() ;
        for(int bulb : bulbs) {
            hm.put(bulb , hm.getOrDefault(bulb,0)+1) ;
        }
        for(int bulb : hm.keySet()) {
            if(hm.get(bulb)%2 == 1) {
                list.add(bulb) ;
            }
        }
        Collections.sort(list) ;
        return list ;
    }
}