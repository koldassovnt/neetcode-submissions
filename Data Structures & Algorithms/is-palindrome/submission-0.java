class Solution {
    public boolean isPalindrome(String s) {
        int l = 0;
        int r = s.length() - 1;

        while (l < r) {
            if (!Character.isAlphabetic(s.charAt(l)) && !Character.isDigit(s.charAt(l))) {
                l++;
                continue;
            }
            if (!Character.isAlphabetic(s.charAt(r)) && !Character.isDigit(s.charAt(r))) {
                r--;
                continue;
            }
            if (Character.toUpperCase(s.charAt(l)) != Character.toUpperCase(s.charAt(r))) {
                return false;
            }
            l++;
            r--;
        }

        return true;
    }
}
