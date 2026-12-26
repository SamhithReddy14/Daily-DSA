class Solution {
    public int splitArray(int[] nums, int k) {
        int n = nums.length ;
        int low = 0 ;
        int high = 0 ;
        for(int i=0 ; i<n ; i++) {
            low = Math.max(low,nums[i]) ;
            high += nums[i] ;
        }
        while(low <= high) {
            int mid = low+(high-low) / 2 ;
            if(cansplit(mid,nums,k)) {
                high = mid-1 ;
            }
            else {
                low = mid+1 ;
            }
        }
        return low ;
    }
    public boolean cansplit(int mid , int nums[] , int k) {
        int currentsum = 0 ;
        int count = 1 ;
        for(int num : nums) {
            if(currentsum+num > mid) {
                currentsum = num ;
                count++ ;
            }
            else {
                currentsum += num ;
            }
        }
        return count <= k ;
    }
}