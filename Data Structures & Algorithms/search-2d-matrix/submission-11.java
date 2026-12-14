class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int totalLength = matrix.length * matrix[0].length;

        int rowLength = matrix.length;
        int colLength = matrix[0].length;

        //     System.out.println("Row Length  =  " + rowLength + " Col Length = " + colLength);
        for (int i = 0; i < totalLength; i++) {
            int left = 0;
            int right = totalLength - 1;

            while (left <= right) {
                int mid = left + (right - left) / 2;
                int midVal = matrix[mid / colLength][mid % colLength];

                if (midVal == target) {
                    return true;
                } else if (midVal < target) {
                    left = mid + 1;
                } else if (midVal > target) {
                    right = mid - 1;
                }
            }
        }
        return false;
    }
    // This appoach iterates rows linearly and uses binary search for column which is in the target
    // number range. The issue here is for larger rows and smaller columns, this is inefficient.
    // Also

    // the early return false is good, but it is O(m+logn) because of the linear row scan. Binary
    // searching the rows too gives O(logm+logn)=O(log(mn)), with O(1) space either way.
    //  public boolean searchMatrix(int[][] matrix, int target) {
    //      int rowLength = matrix.length;
    //      int colLength = matrix[0].length;

    //     System.out.println("Row Length  =  " + rowLength + " Col Length = " + colLength);
    //     for (int i = 0; i < rowLength; i++) {
    //         int[] currentRow = matrix[i];
    //         int left = 0;
    //         int right = colLength - 1;
    //         System.out.println("currentRow  =  " + Arrays.toString(currentRow));

    //         if (currentRow[left] <= target && currentRow[right] >= target) {
    //             System.out.println("ith row  =  " + i + " left = " + left + " right = " + right);

    //             while (left <= right) {
    //                 int mid = left + (right - left) / 2;
    //                 if (currentRow[mid] == target) {
    //                     return true;
    //                 } else if (currentRow[mid] < target) {
    //                     left = mid + 1;
    //                 } else if (currentRow[mid] > target) {
    //                     right = mid - 1;
    //                 }
    //             }
    //             return false;
    //         }
    //     }
    //     return false;
    // }

    // This approach uses flat array to flaten the matrix which is o(mn) timecomplexity, then uses
    // binary search,

    // public boolean searchMatrix(int[][] matrix, int target) {
    //     int[] flat = Arrays.stream(matrix).flatMapToInt(Arrays::stream).toArray();

    //     int left = 0;
    //     int right = flat.length - 1;
    //     int mid = left + (right - left) / 2;

    //     while (left <= right) {
    //         mid = left + (right - left) / 2;
    //         if (flat[mid] == target) {
    //             return true;
    //         } else if (flat[mid] < target) {
    //             left = mid + 1;
    //         } else if (flat[mid] > target) {
    //             right = mid - 1;
    //         }
    //     }
    //     return false;
    // }
}
