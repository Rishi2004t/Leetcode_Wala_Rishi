
import java.util.*;

class Solution {
    public int maxProfit(int n, int[][] edges, int[] score) {

        int[] prereq = new int[n];

        // Store prerequisites
        for (int[] edge : edges) {
            int u = edge[0];
            int v = edge[1];

            prereq[v] |= (1 << u);
        }

        int totalMasks = 1 << n;

        int[] dp = new int[totalMasks];
        Arrays.fill(dp, -1);

        dp[0] = 0;

        for (int mask = 0; mask < totalMasks; mask++) {

            if (dp[mask] == -1) {
                continue;
            }

            int position = Integer.bitCount(mask) + 1;

            for (int node = 0; node < n; node++) {

                int bit = 1 << node;

                // Already processed
                if ((mask & bit) != 0) {
                    continue;
                }

                // Check all prerequisites
                if ((mask & prereq[node]) == prereq[node]) {

                    int newMask = mask | bit;

                    int profit = dp[mask] + score[node] * position;

                    dp[newMask] = Math.max(
                        dp[newMask], profit
                    );
                }
            }
        }

        return dp[totalMasks - 1];
    }
}
