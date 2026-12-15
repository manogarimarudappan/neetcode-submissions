class Solution {
    // Improvised solution is below as second in comments

    //################# Logic ######################
    
    /* The idea: You're looking for the slowest eating speed that still finishes all piles in h
 hours. Instead of trying every speed, you use binary search to guess smartly.

 Step by step:

 Set the range of possible speeds.

 The slowest possible speed is 1 banana/hour.
 The fastest you'd ever need is the size of the biggest pile. Going faster can't help, because each
 pile already takes only 1 hour at that speed. Pick the middle speed and test it. For each pile,
 count how many hours it takes at that speed. Round up, because a partial hour still counts as a
 full hour. For example, 7 bananas at speed 3 takes 3 hours (3 + 3 + 1). Add up the hours for all
 piles.

 Decide which half to keep.

 If the total hours is more than h, the speed is too slow, so throw away everything at or below it
 and try faster speeds. If the total hours is h or less, the speed works. But a slower speed might
 work too, so keep this one as a candidate and try slower speeds. Repeat until the range shrinks to
 a single number. That number is the slowest speed that works. 
 
 ###################### Improvisation ##################
 totalHours += (piles[i] + currentEatingRate - 1) / currentEatingRate; can be used insted of ceil.
 */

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

// class Solution {
//     public int minEatingSpeed(int[] piles, int h) {
//         int left = 1;
//         int right = Arrays.stream(piles).max().getAsInt();

//         while (left < right) {
//             int mid = left + (right - left) / 2;
//             long hours = 0;
//             for (int pile : piles) {
//                 hours += (pile - 1) / mid + 1;
//                 if (hours > h) break;
//             }

//             if (hours > h) left = mid + 1;
//             else right = mid;
//         }
//         return left;
//     }
// }
