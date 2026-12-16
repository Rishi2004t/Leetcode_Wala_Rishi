
class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] left = new int[n];
        int[] right = new int[n];

        // Longest non-decreasing subarray ending at i
        left[0] = 1;

        for (int i = 1; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                left[i] = left[i - 1] + 1;
            } else {
                left[i] = 1;
            }
        }

        // Longest non-decreasing subarray starting at i
        right[n - 1] = 1;

        for (int i = n - 2; i >= 0; i--) {
            if (nums[i] <= nums[i + 1]) {
                right[i] = right[i + 1] + 1;
            } else {
                right[i] = 1;
            }
        }

        int ans = 1;

        for (int i = 0; i < n; i++) {

            // Case 1: No replacement needed
            ans = Math.max(ans, left[i]);

            // Case 2: Replace first element
            if (i == 0 && n > 1) {
                ans = Math.max(ans, 1 + right[1]);
            }

            // Case 3: Replace last element
            else if (i == n - 1 && n > 1) {
                ans = Math.max(ans, left[n - 2] + 1);
            }

            // Case 4: Replace middle element
            else if (i > 0 && i < n - 1) {

                // Both sides can be connected
                if (nums[i - 1] <= nums[i + 1]) {
                    ans = Math.max(ans,
                            left[i - 1] + 1 + right[i + 1]);
                }

                // Connect only left side
                ans = Math.max(ans, left[i - 1] + 1);

                // Connect only right side
                ans = Math.max(ans, 1 + right[i + 1]);
            }
        }

        return Math.min(ans, n);
    }
}
