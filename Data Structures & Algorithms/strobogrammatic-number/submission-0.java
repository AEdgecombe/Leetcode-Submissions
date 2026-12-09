class Solution {
    public boolean isStrobogrammatic(String num) {
        // 0 1 6 8 9 -- these are the digits
        // either same or 6 / 9

        int[] nums = new int[num.length()];

        for (int i = 0; i < num.length(); i++) {
            nums[i] = num.charAt(i) - '0';
        }

        int left = 0;
        int right = nums.length - 1;
        boolean flag = true;

        while (left <= right) {
            if (!((nums[left] == 6 && nums[right] == 9) || (nums[left] == 9 && nums[right] == 6)
                    || (nums[left] == 0 && nums[right] == 0)
                    || (nums[left] == 1 && nums[right] == 1)
                    || (nums[left] == 8 && nums[right] == 8))) {
                flag = false;
                break;
            } else {
                flag = true;
                left++;
                right--;
            }
        }

        return flag;
    }
}