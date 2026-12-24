
class Solution {
    public int leastInterval(char[] tasks, int n) {
        int count[] = new int[26];
        for(char c : tasks) {
            count[c - 'A']++;
        }
        PriorityQueue<Integer> pq = new PriorityQueue<>(Collections.reverseOrder());
        for(int i = 0; i < 26; i++) {
            if(count[i] > 0) {
                pq.add(count[i]);
            }
        }
        int ans = 0;
        while(!pq.isEmpty()) {
            int time = 0;
            int cycle = n + 1;
            ArrayList<Integer> temp = new ArrayList<>();
            while(cycle > 0 && !pq.isEmpty()) {
                int freq = pq.poll();
                freq--;
                time++;
                cycle--;
                if(freq > 0) {
                    temp.add(freq);
                }
            }
            for(int val : temp) {
                pq.add(val);
            }
            if(pq.isEmpty()) {
                ans += time;
            } else {
                ans += n + 1;
            }
        }
        return ans;
    }
}
