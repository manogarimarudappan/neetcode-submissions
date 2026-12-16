class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int l1 = nums1.length;
        int l2 = nums2.length;
        int mergedArrLength = l1 + l2;
        int[] mergedArr = new int[mergedArrLength];

        int i = 0;
        int j = 0;
        int k = 0;

        while (k <= mergedArrLength / 2) {
            if (i == l1) {
                mergedArr[k] = nums2[j];
                j++;
            } else if (j == l2) {
                mergedArr[k] = nums1[i];
                i++;
            } else if (nums1[i] < nums2[j]) {
                mergedArr[k] = nums1[i];
                i++;
            } else {
                mergedArr[k] = nums2[j];
                j++;
            }
            k++;
        }

        if (mergedArr.length % 2 != 0) {
            return (double) mergedArr[mergedArrLength / 2];
        } else {
            return (double) (mergedArr[mergedArrLength / 2] + mergedArr[(mergedArrLength / 2) - 1])
                / 2;
        }

       // System.out.println("Merged Array" + Arrays.toString(mergedArr));
        
    }
}
