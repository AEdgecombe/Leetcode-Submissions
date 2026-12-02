class Solution {
    public String firstPalindrome(String[] words) {
        int index = 0;

        for (String s : words) {
            int l = 0;
            int r = s.length() - 1;
            boolean flag = true;

            while (l < r && flag) {
                if (s.charAt(l) == s.charAt(r)) {
                    l++;
                    r--;
                } else {
                    flag = false;
                    index++;
                }
            }

            if (flag) {
                return words[index];
            }
        }

        return "";
    }
}
