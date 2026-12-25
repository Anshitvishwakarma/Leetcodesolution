class Solution {
    public int maxAbsoluteSum(int[] nums) {
        int curMax = 0;
        int curMin = 0;
        int ans = 0;

        for (int x : nums) {
            curMax = Math.max(x, curMax + x);
            curMin = Math.min(x, curMin + x);
            ans = Math.max(ans, Math.max(curMax, -curMin));
        }

        return ans;
    }
}