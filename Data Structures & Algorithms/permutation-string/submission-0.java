class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] frequenceArrS1 = new int[26];

        for (char ch : s1.toCharArray()) {
            frequenceArrS1[ch - 'a']++;
        }

        int left = 0;
        int matches = 0;
        int[] frequenceArrS2 = new int[26];

        for (int right = 0; right < s2.length(); right++) {
            frequenceArrS2[s2.charAt(right) - 'a']++;

            if (right - left + 1 > s1.length()) {
                frequenceArrS2[s2.charAt(left) - 'a']--;
                left++;
            }

            if (right - left + 1 == s1.length() && Arrays.equals(frequenceArrS1, frequenceArrS2)) {
                return true;
            }
        }

        return false;
    }
}