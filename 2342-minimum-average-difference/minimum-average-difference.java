
class Solution {
    public int minimumAverageDifference(int[] nums) {
        int n = nums.length;
        long[] pre = new long[n + 1];
        long[] suf = new long[n + 1];

        for (int i = 0; i < n; i++) {
            pre[i + 1] = nums[i] + pre[i];
        }

        for (int i = n; i > 0; i--) {
            suf[i - 1] = suf[i] + nums[i - 1];
        }
        long ans = Long.MAX_VALUE;
        int idx = 0;

        for (int i = 0; i < n; i++) {
            long left = pre[i + 1] / (i + 1);
            long right = 0;
            if (i != n - 1) {
                right = suf[i + 1] / (n - i - 1);
            }
            long res = Math.abs(left - right);
            if (res < ans) {
                ans = res;
                idx = i;
            }
        }
        return idx;
    }
}
