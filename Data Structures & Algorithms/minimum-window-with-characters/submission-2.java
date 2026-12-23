class Solution {
    public String minWindow(String s, String t) {
        if (s.length() < t.length()) {
            return "";
        }

        Map<Character, Integer> tFreqMap = new HashMap<>();
        for (char ch : t.toCharArray()) {
            tFreqMap.put(ch, tFreqMap.getOrDefault(ch, 0) + 1);
        }

        int minLen = Integer.MAX_VALUE;
        int matchCount = 0;
        int left = 0;
        int subStart = 0;
        Map<Character, Integer> sFreqMap = new HashMap<>();

        for (int right = 0; right < s.length(); right++) {
            char ch = s.charAt(right);
            sFreqMap.put(ch, sFreqMap.getOrDefault(ch, 0) + 1);

            if (tFreqMap.containsKey(ch) && sFreqMap.get(ch).equals(tFreqMap.get(ch))) {
                matchCount++;
            }

            while (matchCount == tFreqMap.size()) {
                if (right - left + 1 < minLen) {
                    minLen = right - left + 1;
                    subStart = left;
                }

                char leftCh = s.charAt(left);
                sFreqMap.put(leftCh, sFreqMap.get(leftCh) - 1);

                if (tFreqMap.containsKey(leftCh)
                    && sFreqMap.get(leftCh) < (tFreqMap.get(leftCh))) {
                    matchCount--;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(subStart, subStart + minLen);
    }
}
