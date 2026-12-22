class Solution {
    public int characterReplacement(String s, int k) {
        int longest = 0;
        int maxFreq = 0;
        int left = 0;
        int[] freq = new int[26];

        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            freq[ch - 'A']++;
            maxFreq = Math.max(maxFreq, freq[ch - 'A']);

            while ((i - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }

            longest = Math.max(longest, i - left + 1);
        }

        return longest;
    }
}
