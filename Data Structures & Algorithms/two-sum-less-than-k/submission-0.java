class Solution {
    public int twoSumLessThanK(int[] nums, int k) {
        Arrays.sort(nums);
        int left = 0;
        int right = nums.length - 1;
        int solution = -1;

        while (left < right) {
            int sum = nums[left] + nums[right];
            if (sum < k) {
                if (sum > solution) {
                    solution = sum;
                }
                left++;
            } else {
                right--;
            }
        }

        return solution;
    }
}