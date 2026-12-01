class Solution {
    public int carFleet(int target, int[] position, int[] speed) {
        int n = position.length;
        int[][] positionSpeed = new int[n][2];

        for (int i = 0; i < n; i++) {
            positionSpeed[i][0] = position[i];
            positionSpeed[i][1] = speed[i];
        }

        Arrays.sort(positionSpeed, (a, b) -> Integer.compare(b[0], a[0]));

        Deque<Double> stack = new ArrayDeque<>();

        for (int i = 0; i < n; i++) {
            double arrivalTime = (target - positionSpeed[i][0]) / (double) positionSpeed[i][1];

            if (stack.isEmpty() || arrivalTime > stack.peek()) {
                stack.push(arrivalTime);
            }
        }

        return stack.size();
    }
}
