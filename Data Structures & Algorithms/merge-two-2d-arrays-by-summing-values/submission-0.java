class Solution {
    public int[][] mergeArrays(int[][] nums1, int[][] nums2) {
        int i = 0;
        int j = 0;
        int n = nums1.length;
        int m = nums2.length;

        List<int[]> output = new ArrayList<>();

        while (i < n && j < m) {
            int id1 = nums1[i][0], val1 = nums1[i][1];
            int id2 = nums2[j][0], val2 = nums2[j][1];

            if (id1 == id2) {
                output.add(new int[] {id1, val1 + val2});
                i++;
                j++;
            } else if (id1 < id2) {
                output.add(new int[] {id1, val1});
                i++;
            } else {
                output.add(new int[] {id2, val2});
                j++;
            }
        }

        while(i < n){
            output.add(nums1[i++]);
        }
        while(j < m){
            output.add(nums2[j++]);
        }

        return output.toArray(new int[output.size()][]);
    }
}
