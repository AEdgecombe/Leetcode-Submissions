class Solution {
    public int maxArea(int[] heights) {
        int l = 0;
        int r = heights.length - 1;
        int solution = 0;

        while (l < r) {
            int minSide = Math.min(heights[l], heights[r]);
            int width = r - l;
            int water = minSide * width;

            if (water > solution) {
                solution = water;
            }

            if (heights[l] < heights[r]) {
                l++;
            } else {
                r--;
            }
        }

        return solution;
    }
}
