class Solution {
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }

        StringBuilder sb = new StringBuilder();
        String first = strs[0];

        for (int j = 0; j < first.length(); j++) {
            char target = first.charAt(j);

            for (int i = 1; i < strs.length; i++) {
                if (j >= strs[i].length() || strs[i].charAt(j) != target) {
                    return sb.toString();
                }
            }

            sb.append(target);
        }

        return sb.toString();
    }
}