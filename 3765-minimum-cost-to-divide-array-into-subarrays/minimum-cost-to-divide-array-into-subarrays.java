
class Solution {
    public long minimumCost(int[] nums, int[] cost, int k) {
        int n = nums.length;

        long[] prefixNums = new long[n + 1];
        long[] prefixCost = new long[n + 1];

        // Step 1: Calculate prefix sums
        for (int i = 0; i < n; i++) {
            prefixNums[i + 1] = prefixNums[i] + nums[i];
            prefixCost[i + 1] = prefixCost[i] + cost[i];
        }

        // Step 2: Initialize DP
        long[] dp = new long[n + 1];

        for (int i = 1; i <= n; i++) {
            dp[i] = Long.MAX_VALUE;
        }

        // Step 3: DP transitions
        for (int i = 1; i <= n; i++) {

            for (int j = 0; j < i; j++) {

                long currentCost =
                    dp[j] +
                    prefixNums[i] *
                    (prefixCost[i] - prefixCost[j]);

                // Add the cost of making a cut
                if (j > 0) {
                    currentCost +=
                        (long) k *
                        (prefixCost[n] - prefixCost[j]);
                }

                dp[i] = Math.min(dp[i], currentCost);
            }
        }

        // Step 4: Add the fixed contribution
        return dp[n] + (long) k * prefixCost[n];
    }
}
