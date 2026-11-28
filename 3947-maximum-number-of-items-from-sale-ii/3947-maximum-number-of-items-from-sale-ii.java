import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];

        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] multiples = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                multiples[i] += freq[j];
            }
        }

        Integer[] order = new Integer[n];

        for (int i = 0; i < n; i++) {
            order[i] = i;
        }

        Arrays.sort(order, (a, b) ->
            Integer.compare(items[a][1], items[b][1])
        );

        long remaining = budget;
        long bonus = 0;

        for (int idx : order) {
            long price = items[idx][1];
            long free = multiples[items[idx][0]] - 1;

            if (price >= 2 * minPrice) {
                break;
            }

            long count = Math.min(free, remaining / price);

            bonus += count;
            remaining -= count * price;

            if (count < free) {
                break;
            }
        }

        return (int)(2 * bonus + remaining / minPrice);
    }
}