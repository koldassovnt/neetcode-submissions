class Solution {
    public boolean checkInclusion(String s1, String s2) {
        if (s1.length() > s2.length()) {
            return false;
        }

        int[] frequenceArrS1 = new int[26];
        for (char c : s1.toCharArray()) {
            frequenceArrS1[c - 'a']++;
        }

        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (frequenceArrS1[i] == 0) {
                matches++;
            }
        }

        int left = 0;
        int[] frequenceArrS2 = new int[26];

        for (int right = 0; right < s2.length(); right++) {
            int id = s2.charAt(right) - 'a';

            if (frequenceArrS2[id] == frequenceArrS1[id])
                matches--;
            frequenceArrS2[id]++;
            if (frequenceArrS2[id] == frequenceArrS1[id])
                matches++;

            if (right - left + 1 > s1.length()) {
                int leftId = s2.charAt(left) - 'a';
                if (frequenceArrS2[leftId] == frequenceArrS1[leftId])
                    matches--;
                frequenceArrS2[leftId]--;
                if (frequenceArrS2[leftId] == frequenceArrS1[leftId])
                    matches++;
                left++;
            }

            if (right - left + 1 == s1.length() && matches == 26) {
                return true;
            }
        }

        return false;
    }
}