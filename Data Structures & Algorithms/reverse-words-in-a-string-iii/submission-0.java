class Solution {
    public String reverseWords(String s) {
        if (s.length() == 1) {
            return s;
        }
        char[] array = s.toCharArray();
        int start = 0;

        for (int i = 0; i <= array.length; i++) {
            if (i == array.length || array[i] == ' ') {
                int left = start;
                int right = i - 1;
                while (left < right) {
                    char temp = array[left];
                    array[left] = array[right];
                    array[right] = temp;
                    left++;
                    right--;
                }
                start = i + 1;
            }
        }

        String solution = new String(array);

        return solution;
    }
}