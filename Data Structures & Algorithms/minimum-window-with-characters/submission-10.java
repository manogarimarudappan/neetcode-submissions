class Solution {
    //========================= Optimal approach ======================

    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }
        int n = s.length();
        HashMap<Character, Integer> need = new HashMap();
        HashMap<Character, Integer> seen = new HashMap();

        int startIndex = 0;
        int have = 0;

        int minLength = Integer.MAX_VALUE;

        for (int i = 0; i < t.length(); i++) {
            need.put(t.charAt(i), need.getOrDefault(t.charAt(i), 0) + 1);
        }
        int requiredLen = need.size();
        System.out.println("t = " + need);
        int l = 0;
        for (int r = 0; r < n; r++) {
            Character currentChar = s.charAt(r);
            // Expanding the window until the window gets all the required Character
            if (requiredLen != have) {
                seen.put(currentChar, seen.getOrDefault(currentChar, 0) + 1);

                if (need.containsKey(currentChar)) {
                    if (seen.get(currentChar).equals(need.get(currentChar))) {
                        have++;
                    }
                }
            }
            // Shrink to find the minimum valid window
            while (requiredLen == have) {
                Character lChar = s.charAt(l);
                seen.put(lChar, seen.get(lChar) - 1);
                if (need.containsKey(lChar)) {
                    if (seen.get(lChar) < need.get(lChar)) {
                        have--;
                        if (r - l + 1 < minLength) {
                            minLength = r - l + 1;
                            startIndex = l;
                        }
                    }
                }
                l++;
            }
        }

        // return s.substring(startIndex, startIndex + minLength);
        return minLength == Integer.MAX_VALUE ? ""
                                              : s.substring(startIndex, startIndex + minLength);
    }

    // ================== First tried approach =====================
    // public String minWindow(String s, String t) {
    //     if (s.length() < t.length()) {
    //         return "";
    //     }
    //     int n = s.length();
    //     HashMap<Character, Integer> need = new HashMap();
    //     HashMap<Character, Integer> have = new HashMap();
    //     HashMap<Character, Integer> seen = new HashMap();
    //     int startIndex = 0;
    //     // int endIndex = 0;

    //     int minLength = Integer.MAX_VALUE;

    //     for (int i = 0; i < t.length(); i++) {
    //         need.put(t.charAt(i), need.getOrDefault(t.charAt(i), 0) + 1);
    //     }
    //     System.out.println("t = " + need);
    //     int l = 0;
    //     for (int r = 0; r < n; r++) {
    //         Character currentChar = s.charAt(r);
    //         // Expanding the window until the window gets all the required Character
    //         if (!need.equals(have)) {
    //             seen.put(currentChar, seen.getOrDefault(currentChar, 0) + 1);

    //             if (need.containsKey(currentChar)) {
    //                 //    seen.put(currentChar, seen.getOrDefault(currentChar, 0) + 1);

    //                 if (seen.get(currentChar).equals(need.get(currentChar))) {
    //                     have.put(currentChar, need.get(currentChar));
    //                 }
    //             }
    //         }
    //         // Shrink to find the minimum valid window
    //         while (need.equals(have)) {
    //             Character lChar = s.charAt(l);
    //             seen.put(lChar, seen.get(lChar) - 1);
    //             if (need.containsKey(lChar)) {
    //                 if (seen.get(lChar) < need.get(lChar)) {
    //                     have.put(lChar, need.get(lChar) - 1);
    //                     if (r - l + 1 < minLength) {
    //                         minLength = r - l + 1;
    //                         startIndex = l;
    //                     }
    //                 }
    //             }
    //             l++;
    //         }
    //     }

    //     // return s.substring(startIndex, startIndex + minLength);
    //     return minLength == Integer.MAX_VALUE ? ""
    //                                           : s.substring(startIndex, startIndex + minLength);
    // }
}
