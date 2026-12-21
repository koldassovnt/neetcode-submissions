class Solution {
    public int lengthOfLongestSubstring(String s) {
        int longest = 0;
        Set<Character> seen = new HashSet<>();
        int left = 0;

        for (int i = 0; i < s.length(); i++) {
            while (seen.contains(s.charAt(i))) {
                seen.remove(s.charAt(left));
                left++;
            }
            seen.add(s.charAt(i));
            longest = Math.max(longest, i - left + 1);
        }
        
        return longest;
    }
}