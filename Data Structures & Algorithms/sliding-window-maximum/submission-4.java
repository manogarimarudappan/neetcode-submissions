class Solution {
    public int[] maxSlidingWindow(int[] nums, int k) {
        int n = nums.length;
        int l = 0, r = 0;
        int[] output = new int[n - k + 1];

        Deque<Integer> deque = new ArrayDeque();

        while (r < n) {
            // 1. Removing all the smaller elements than r in the window.
            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[r]) {
                deque.removeLast();
            }
            deque.addLast(r);

            // 2. Removing elements that are not in the window
            if (l > deque.peekFirst()) {
                deque.removeFirst();
            }

            // 3. Add the first element which is the largest value index in the window
            if ((r + 1) >= k) {
                output[l] = nums[deque.getFirst()];
                l++;
            }
            r++;
        }
        return output;
    }
}

//   int currentWindowLength = r - l + 1;

//             System.out.println(
//                 "l= " + l + " r= " + r + " currentWindowLength " + currentWindowLength + " k " +
//                 k);
//             if (currentWindowLength < k) {
//                 System.out.println("1st " + currentWindowLength + " k " + k);
//                 currentMax = Math.max(currentMax, nums[r]);
//             }

//             if (currentWindowLength == k) {
//                 System.out.println("2nd " + currentWindowLength + " k " + k);
//                 currentMax = Math.max(currentMax, nums[r]);
//                 list.add(currentMax);

//                 l++;
//             }
