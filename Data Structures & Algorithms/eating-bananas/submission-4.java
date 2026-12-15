class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int right = Arrays.stream(piles).max().getAsInt();
        int left = 1;

        while (left < right) {
            int currentEatingRate = left + (right - left) / 2;
            long totalHours = 0;
            for (int i = 0; i < piles.length; i++) {
                totalHours += (long) Math.ceil((double) piles[i] / currentEatingRate);
            }

            if (totalHours > h) {
                left = currentEatingRate + 1;
            } else {
                right = currentEatingRate;
            }
        }
        return left;
    }
}
