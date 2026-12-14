class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        // int[] flat = Arrays.stream(matrix).flatMapToInt(Arrays::stream).toArray();

        // int left = 0;
        // int right = flat.length - 1;
        // int mid = left + (right - left) / 2;

        int rowLength = matrix.length;
        int colLength = matrix[0].length;

        System.out.println("Row Length  =  " + rowLength + " Col Length = " + colLength);
        for (int i = 0; i < rowLength; i++) {
            int[] currentRow = matrix[i];
            int left = 0;
            int right = colLength - 1;
            //    int mid = left + (right - left) / 2;
               System.out.println("currentRow  =  " +Arrays.toString(currentRow));

            if (currentRow[left] <= target && currentRow[right] >= target) {
                System.out.println("ith row  =  " + i + " left = " + left + " right = " + right);
                while (left <= right) {
                  int  mid = left + (right - left) / 2;
                    if (currentRow[mid] == target) {
                        return true;
                    } else if (currentRow[mid] < target) {
                        left = mid + 1;
                    } else if (currentRow[mid] > target) {
                        right = mid - 1;
                    }
                }
                
            }
        }
        return false;
    }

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
