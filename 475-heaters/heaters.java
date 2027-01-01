class Solution {
    public int findRadius(int[] houses, int[] heaters) {
        Arrays.sort(houses);
        Arrays.sort(heaters);
        int low = 0;
        int high = 1000000000;
        while(low <= high) {
            int mid = low + (high - low) / 2;
            int idx = 0;
            int index = 0;
            while(idx < houses.length && index < heaters.length) {
                if(houses[idx] >= heaters[index] - mid &&
                   houses[idx] <= heaters[index] + mid) {
                    idx++;
                }
                else if(houses[idx] < heaters[index] - mid) {
                    break;
                }
                else {
                    index++;
                }
            }
            if(idx == houses.length) {
                high = mid - 1;
            }
            else {
                low = mid + 1;
            }
        }
        return low;
    }
}