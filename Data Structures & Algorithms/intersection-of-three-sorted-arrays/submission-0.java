class Solution {
    public int[] arraysIntersection(int[] arr1, int[] arr2, int[] arr3) {
        List<Integer> solution = new ArrayList<>();
        int i = 0, j = 0, k = 0;

        while (i < arr1.length && j < arr2.length && k < arr3.length) {
            if (arr1[i] == arr2[j] && arr2[j] == arr3[k]) {
                solution.add(arr1[i]);
                i++;
                j++;
                k++;
            } else if (arr1[i] < arr2[j]) {
                i++;
            } else if (arr2[j] < arr3[k]) {
                j++;
            } else {
                k++;
            }
        }

        int[] result = solution.stream().mapToInt(Integer::intValue).toArray();

        return result;
    }
}