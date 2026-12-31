
class Solution {
    public String longestCommonPrefix(String[] strs) {

        String res = "";

        if (strs.length == 0) {
            return res;
        }

        for (int j = 0; j < strs[0].length(); j++) {

            for (int i = 1; i < strs.length; i++) {

                if (j >= strs[i].length() ||
                    strs[0].charAt(j) != strs[i].charAt(j)) {
                    return res;
                }
            }

            res += strs[0].charAt(j);
        }

        return res;
    }
}
