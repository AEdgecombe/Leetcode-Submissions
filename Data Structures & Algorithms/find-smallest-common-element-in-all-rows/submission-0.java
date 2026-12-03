class Solution {
    public int smallestCommonElement(int[][] mat) {
        int solution = -1;

        int[] count = new int[10001];

        for (int i = 0; i < mat.length; i++) {
            for (int j = 0; j < mat[i].length; j++) {
                int val = mat[i][j];
                count[val]++;
            }
        }

        for (int k = 0; k < count.length; k++) {
            if (count[k] == mat.length) {
                solution = k;
                break;
            }
        }

        return solution;


    }
}
