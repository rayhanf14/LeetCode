class Solution {
    public int[] simulateArray(int[] nums, int k) {
        while (k > 0) {
            int[] updated = Arrays.copyOf(nums, nums.length);
            for (int i = 0; i < nums.length; i++) {
                if (i > 0 && nums[i] > nums[i - 1]) {
                    updated[i]++;
                }
                if (i < nums.length - 1 && nums[i] <= nums[i + 1]) {
                    updated[i]--;
                }
            }
            nums = updated;
            k--;
        }
        return nums;
    }
}