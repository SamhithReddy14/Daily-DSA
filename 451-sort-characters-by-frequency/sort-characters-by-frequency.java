class Solution {
    public String frequencySort(String s) {
        HashMap<Character,Integer> map = new HashMap<>() ;
        for(int i=0 ; i<s.length() ; i++) {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        PriorityQueue<Character> maxHeap = new PriorityQueue<>((a, b) -> map.get(b) - map.get(a));
        for (char key : map.keySet()) {
            maxHeap.add(key);
        }
        StringBuilder sb = new StringBuilder();
        while(!maxHeap.isEmpty()) {
            char val = maxHeap.poll();
            int count = map.get(val);
            for(int i=0 ; i<count ; i++) {
                sb.append(val);
            }
        }
        return sb.toString() ;
    }
}