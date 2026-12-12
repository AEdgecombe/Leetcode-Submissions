class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        // can we add all 0s to nums2

        // need to access the mth element and increase to m+n

        int leftElement = m; // while less than m + n
        int rightElement = 0; // while less than n

        while(leftElement < m + n){
            nums1[leftElement] = nums2[rightElement];
            leftElement++;
            rightElement++;
        }

        Arrays.sort(nums1);
    }
}