class Solution {
    public int maxScore(String s) {
        int max = 0;
        int ones = 0;
        int zeroes = 0;

        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == '1') {
                ones++;
            } else {
                zeroes++;
            }
        }

        int zeroesLeft = 0;
        int onesRight = ones;

        for (int j = 0; j < s.length() - 1; j++) {
            if (s.charAt(j) == '0') {
                zeroesLeft++;
            } else {
                onesRight--;
            }
            max = Math.max(max, zeroesLeft + onesRight);
        }

        return max;
    }
}