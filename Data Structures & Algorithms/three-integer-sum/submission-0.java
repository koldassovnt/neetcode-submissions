class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();

        Arrays.sort(nums);

        for (int i = 0; i < nums.length; i++) {

            if (i > 0 && nums[i] == nums[i - 1]) {
                continue;
            }

            int l = i + 1;
            int r = nums.length - 1;

            while (l < r) {
                int sumOfTwo = nums[l] + nums[r];

                if (sumOfTwo == (-1) * nums[i]) {
                    result.add(List.of(nums[l], nums[r], nums[i]));
                    
                    while (l < r && nums[l] == nums[l + 1]) {
                        l++;
                    }
                    while (l < r && nums[r] == nums[r - 1]) {
                        r--;
                    }
                    l++;
                    r--;
                } else if (sumOfTwo < (-1) * nums[i]) {
                    l++;
                } else {
                    r--;                    
                }
            }
        }

        return result;
    }
}