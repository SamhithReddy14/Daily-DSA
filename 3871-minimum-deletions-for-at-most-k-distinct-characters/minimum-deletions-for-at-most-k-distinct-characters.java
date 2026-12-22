class Solution {
    public int minDeletion(String s, int k) {
        int[] count = new int[26];
        for (int i = 0; i < s.length(); i++) {
            count[s.charAt(i) - 'a']++;
        }
        Arrays.sort(count);

        int distinct = 0;
        for (int c : count) {
            if (c > 0) {
                distinct++;
            }
        }

        int deletionsToRemove = distinct - k;
        if (deletionsToRemove <= 0) {
            return 0;
        }

        int deletions = 0;
        for (int c : count) {
            if (c == 0) {
                continue;
            }
            deletions += c;
            deletionsToRemove--;
            if (deletionsToRemove == 0) {
                break;
            }
        }

        return deletions;
    }
}