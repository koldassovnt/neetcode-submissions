class Solution {
    public int characterReplacement(String s, int k) {
        int longest = 0;
        int maxFreq = 0;
        int left = 0;
        Map<Character, Integer> windowFreq = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            int newFreq = windowFreq.getOrDefault(ch, 0) + 1;
            windowFreq.put(ch, newFreq);
            maxFreq = Math.max(maxFreq, newFreq);

            while ((i - left + 1) - maxFreq > k) {
                char leftCh = s.charAt(left);
                windowFreq.put(leftCh, windowFreq.get(leftCh) - 1);
                left++;
            }

            longest = Math.max(longest, i - left + 1);
        }

        return longest;
    }
}
