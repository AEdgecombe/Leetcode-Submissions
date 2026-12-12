class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int leftElement = m;
        int rightElement = 0;

        while (leftElement < m + n) {
            nums1[leftElement] = nums2[rightElement];
            leftElement++;
            rightElement++;
        }

        Arrays.sort(nums1);
    }
}