class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0 ; i<nums.length ; i++  ) {
            map.put(nums[i],i);
        }
        for(int arr[] : operations) {
            int a = arr[0];
            int b = arr[1];
            if(!map.containsKey(a) || map.containsKey(b)) continue ;
            int idx = map.get(a);
            nums[idx] = b ;
            map.remove(a);
            map.put(b,idx);
        }
        return nums ;
    }
}