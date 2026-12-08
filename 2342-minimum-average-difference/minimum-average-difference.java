class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long prefixsum[] = new long[n];
        prefixsum[0] = nums[0];
        for(int i = 1; i < n; i++) {
            prefixsum[i] = prefixsum[i - 1] + nums[i];
        }
        long min = Long.MAX_VALUE;
        int idx = 0;
        for(int i = 0; i < n; i++) {
            long avg1 = prefixsum[i] / (i + 1);
            long avg2 = 0;
            if(i != n - 1) {
                avg2 = (prefixsum[n - 1] - prefixsum[i]) / (n - i - 1);
            }
            long diff = Math.abs(avg1 - avg2);
            if(diff < min) {
                min = diff;
                idx = i;
            }
        }
        return idx;
    }
}