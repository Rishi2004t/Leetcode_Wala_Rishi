class Solution {
    public int minimumBuckets(String hamsters) {

        char[] arr = hamsters.toCharArray();
        int n = arr.length;

        int buckets = 0;

        for (int i = 0; i < n; i++) {

            if (arr[i] != 'H') {
                continue;
            }

            // Left side already has a bucket
            if (i > 0 && arr[i - 1] == 'B') {
                continue;
            }

            // Prefer placing bucket on the right
            if (i + 1 < n && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                buckets++;
            }

            // Otherwise place bucket on the left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                buckets++;
            }

            // No available position
            else {
                return -1;
            }
        }

        return buckets;
    }
}