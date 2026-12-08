class Solution {
    public int[] dailyTemperatures(int[] temperatures) {
        int r = 0;
        int[] posArray = new int[temperatures.length];
        for (int i = 0; i < temperatures.length; i++) {
            r = i + 1;
            int increasedTempPos = 1;
            // System.out.println(
            //     "Starting     increasedTempPos " + increasedTempPos + " r = " + r + " i= " + i);

            while (r < temperatures.length && temperatures[i] >= temperatures[r]) {
                r++;
                increasedTempPos++;
               
            }

            //  System.out.println(
            //         "increasedTempPos " + increasedTempPos + " r = " + r + " i= " + i);
            if (r >= temperatures.length) {
                posArray[i] = 0;
            } else {
                posArray[i] = increasedTempPos;
            }
        }
        return posArray;
    }
}
