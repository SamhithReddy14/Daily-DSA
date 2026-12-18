class Solution {
    private int digitSum(int val) {
        int ans = 0;
        while (val > 0) {
            ans += val % 10;
            val /= 10;
        }
        return ans;
    }
    public long countPairs(int[] nums, int d) {
        int n = nums.length;
        int[] sums = new int[n];
        int maxSum = 0;
        for (int i = 0; i < n; i++) {
            sums[i] = digitSum(nums[i]);
            if (sums[i] > maxSum) maxSum = sums[i];
        }

        long[] freq = new long[maxSum + 1];
        long count = 0;

        for (int j = d; j < n; j++) {
            freq[sums[j - d]]++;
            count += freq[sums[j]];
        }

        return count;
    }
}