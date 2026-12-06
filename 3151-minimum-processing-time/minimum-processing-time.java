class Solution {
    public int minProcessingTime(List<Integer> processorTime, List<Integer> tasks) {
        Collections.sort(processorTime);
        Collections.sort(tasks);
        int max = Integer.MIN_VALUE ;
        int idx=0;
        int n = tasks.size();
        for(int i=n-1 ; i>=0 ; i-=4) {
            int curr = processorTime.get(idx)+tasks.get(i);
            max = Math.max(max,curr);
            idx++;
        }
        return max ;
    }
}