class Solution {
    public int maxArea(int[] heights) {
        int maxArea = 0;
        int l = 0;
        int r = heights.length - 1;

        while (l < r) {
            int minH = Math.min(heights[l], heights[r]);
            int currArea = minH * (r - l);
            maxArea = Math.max(maxArea, currArea);
            
            if (heights[l] <= heights[r]) {
                int cur = heights[l];
                while (l < r && heights[l] <= cur) {
                    l++;
                }
            } else {
                int cur = heights[r];
                while (l < r && heights[r] <= cur) {
                    r--;
                }
            }
        }

        return maxArea;
    }
}
