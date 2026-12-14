class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int[] flat = Arrays.stream(matrix).flatMapToInt(Arrays::stream).toArray();

        int left = 0;
        int right = flat.length - 1;
        int mid = left + (right - left) / 2;

        while (left <= right) {
            mid = left + (right - left) / 2;
            if (flat[mid] == target) {
                return true;
            } else if (flat[mid] < target) {
                left = mid + 1;
            } else if (flat[mid] > target) {
                right = mid - 1;
            }
        }
        return false;
    }
}
