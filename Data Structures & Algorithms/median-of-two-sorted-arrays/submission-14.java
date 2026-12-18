class Solution {
    public double findMedianSortedArrays(int[] nums1, int[] nums2) {

        // Take array with least numbers as A and other one as B. Do Binary search on small element array (A) , here take right as Length instead of Length -1 , because the window may take all items of A. To calculate left part length of A, add +1 int TleftLen = (l1 + l2 + 1) / 2; to support odd arrays.
        int[] A;
        int[] B;
        if (nums1.length <= nums2.length) {
            A = nums1;
            B = nums2;
        } else {
            B = nums1;
            A = nums2;
        }

        int l1 = A.length;
        int l2 = B.length;
        int totalLength = l1 + l2;

        int TleftLen = (l1 + l2 + 1) / 2; //+1 is needed to work for odd and even arrays
      //  int TrightLen = totalLength - TleftLen;

        int l = 0;
        int r = A.length; // partition may take all of A

        while (l <= r) {
            int ABreak = (l + (r - l) / 2);
            int BBreak = TleftLen - ABreak;

            // The below ternary operations are used to handle the conditions in which the left or
            // right partions can have no elements. In such cases A[-1] will throw index out pf
            // bound exceptions.
            int aLeft = ABreak == 0 ? Integer.MIN_VALUE : A[ABreak - 1];
            int aRight = ABreak == l1 ? Integer.MAX_VALUE : A[ABreak];
            int bLeft = BBreak == 0 ? Integer.MIN_VALUE : B[BBreak - 1];
            int bRight = BBreak == l2 ? Integer.MAX_VALUE : B[BBreak];

            if ((aLeft <= bRight) && (bLeft <= aRight)) {
                if (totalLength % 2 == 0) {
                    long bMid = Math.max(aLeft, bLeft);
                    long mid = Math.min(aRight, bRight);

                    return (double) (bMid + mid) / 2;
                } else {
                    return (double) Math.max(aLeft, bLeft);
                }
            } else if (aLeft > bRight) {
                r = ABreak - 1;

            } else if (bLeft > aRight) {
                l = ABreak + 1;
            }
        }
        // System.out.println("l1Break = " + A[l1Break] + " l2Break = " + B[l2Break]
        //     + " r1Break = " + A[r1Break] + " r2Break = " + B[r2Break]);
        throw new IllegalArgumentException("Input arrays are not sorted");
    }
    //     int l1 = nums1.length;
    //     int l2 = nums2.length;
    //     int mergedArrLength = l1 + l2;
    //     int[] mergedArr = new int[(mergedArrLength / 2 +1)];

    //     int i = 0;
    //     int j = 0;
    //     int k = 0;

    //     while (k <= mergedArrLength / 2) {
    //         if (i == l1) {
    //             mergedArr[k] = nums2[j];
    //             j++;
    //         } else if (j == l2) {
    //             mergedArr[k] = nums1[i];
    //             i++;
    //         } else if (nums1[i] < nums2[j]) {
    //             mergedArr[k] = nums1[i];
    //             i++;
    //         } else {
    //             mergedArr[k] = nums2[j];
    //             j++;
    //         }
    //         k++;
    //     }
    //     // System.out.println("Merged Array" + Arrays.toString(mergedArr));
    //     if (mergedArrLength % 2 != 0) {
    //         return (double) mergedArr[mergedArrLength / 2];
    //     } else {
    //         return (double) (mergedArr[mergedArrLength / 2] + mergedArr[(mergedArrLength / 2)
    //         - 1])
    //             / 2;
    //     }
    // }
}
