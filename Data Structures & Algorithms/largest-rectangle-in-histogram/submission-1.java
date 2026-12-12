class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
        int maxArea = heights[0];
        Deque<Integer> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            int currHeight = heights[i];

            while (!stack.isEmpty() && currHeight < heights[stack.peek()]) {
                int topId = stack.pop();
                int height = heights[topId];
                int width = stack.isEmpty() ? i : (i - stack.peek() - 1);
                int area = height * width;
                maxArea = Math.max(maxArea, area);
            }

            stack.push(i);
        }

        while (!stack.isEmpty()) {
            int topId = stack.pop();
            int height = heights[topId];
            int width = stack.isEmpty() ? n : (n - stack.peek() - 1);
            int area = height * width;
            maxArea = Math.max(maxArea, area);
        }

        return maxArea;
    }
}
