class Solution {
    public int characterReplacement(String s, int k) {
        int l = 0;
        int maxWindowLength = 0;
        int maxFrequency = 0;

        HashMap<Character, Integer> charMap = new HashMap<>();

        for (int r = 0; r < s.length(); r++) {
            charMap.put(s.charAt(r), (charMap.getOrDefault(s.charAt(r), 0) + 1));
            maxFrequency = Math.max(maxFrequency, charMap.get(s.charAt(r)));

            while ((r - l + 1) - maxFrequency > k) {
                charMap.put(s.charAt(l), (charMap.get(s.charAt(l)) - 1));
                l++;
            }
            maxWindowLength = Math.max(maxWindowLength, r - l + 1);
        }
        return maxWindowLength;
    }
}
