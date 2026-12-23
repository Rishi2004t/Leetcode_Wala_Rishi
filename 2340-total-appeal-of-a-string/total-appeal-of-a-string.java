
class Solution {
    public long appealSum(String s) {

        int n = s.length();

        // Store previous occurrence of each character
        int[] last = new int[26];

        // Initially no character has appeared
        for (int i = 0; i < 26; i++) {
            last[i] = -1;
        }

        long ans = 0;

        // Process every character
        for (int i = 0; i < n; i++) {

            int index = s.charAt(i) - 'a';

            // Number of possible starting positions
            int left = i - last[index];

            // Number of possible ending positions
            int right = n - i;

            // Contribution of current character
            ans += (long) left * right;

            // Update previous occurrence
            last[index] = i;
        }

        return ans;
    }
}
