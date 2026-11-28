import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;

        // Step 1: Count frequency of each factor
        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        // Step 2: Count items divisible by each factor
        int[] divisibleCount = new int[n + 1];

        for (int f = 1; f <= n; f++) {
            for (int j = f; j <= n; j += f) {
                divisibleCount[f] += freq[j];
            }
        }

        // Step 3: Find minimum price
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }

        // Step 4: Store [price, double-value copy count]
        long[][] offers = new long[n][2];

        for (int i = 0; i < n; i++) {
            int factor = items[i][0];
            int price = items[i][1];

            // Exclude the item itself
            int freeCount = divisibleCount[factor] - 1;

            offers[i][0] = price;
            offers[i][1] = freeCount;
        }

        // Step 5: Sort offers by price
        Arrays.sort(offers,
            (a, b) -> Long.compare(a[0], b[0]));

        // Step 6: Buy double-value copies greedily
        long remaining = budget;
        long doubleCopies = 0;

        for (int i = 0; i < n; i++) {

            long price = offers[i][0];
            long count = offers[i][1];

            // No benefit over buying ordinary copies
            if (price >= 2L * minPrice) {
                break;
            }

            // No later offer can be affordable either
            if (price > remaining) {
                break;
            }

            long take = Math.min(count, remaining / price);

            doubleCopies += take;
            remaining -= take * price;
        }

        // Step 7: Buy ordinary copies with remaining budget
        long normalCopies = remaining / minPrice;

        return (int)(2 * doubleCopies + normalCopies);
    }
}