class Solution {
    public boolean checkInclusion(String s1, String s2) {

        if(s1.length() > s2.length()){
            return false;
        }
        int windowLength = s1.length();
        int[] s1Count = new int[26];
        int[] currentWindowCount = new int[26];

        for (int i = 0; i < s1.length(); i++) {
            s1Count[s1.charAt(i) - 'a']++;
        }

        int l = 0;
        for (int r = 0; r < s2.length(); r++) {
            currentWindowCount[s2.charAt(r) - 'a']++;

            while (r - l + 1 > windowLength) { // If window is greater than S1, reduce window size
                currentWindowCount[s2.charAt(l) - 'a']--;
                l++;
            }

            if (Arrays.equals(currentWindowCount,s1Count)) {
                return true;
            }
        }
        return false;
    }
}
