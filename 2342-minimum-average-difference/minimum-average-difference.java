
class Solution {
    public int minimumAverageDifference(int[] nums) {

        int n = nums.length;

        long totalSum = 0;

        // Calculate total sum
        for (int num : nums) {
            totalSum += num;
        }

        long leftSum = 0;
        long minDifference = Long.MAX_VALUE;

        int answer = 0;

        for (int i = 0; i < n; i++) {

            leftSum += nums[i];

            long leftAverage = leftSum / (i + 1);

            long rightSum = totalSum - leftSum;

            long rightAverage = 0;

            if (i != n - 1) {
                rightAverage = rightSum / (n - i - 1);
            }

            long difference = Math.abs(leftAverage - rightAverage);

            if (difference < minDifference) {
                minDifference = difference;
                answer = i;
            }
        }

        return answer;
    }
}
