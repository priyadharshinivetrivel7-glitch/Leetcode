import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        int[] multiples = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                multiples[i] += freq[j];
            }
        }

        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            minPrice = Math.min(minPrice, item[1]);
        }

        TreeMap<Integer, Long> slots = new TreeMap<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            int freeCount = multiples[factor] - 1;

            if (freeCount > 0 && price < 2 * minPrice) {
                slots.put(price,
                    slots.getOrDefault(price, 0L) + freeCount);
            }
        }

        long remaining = budget;
        long total = 0;

        for (Map.Entry<Integer, Long> entry : slots.entrySet()) {
            int price = entry.getKey();
            long count = entry.getValue();

            long buy = Math.min(count, remaining / price);

            total += buy * 2;
            remaining -= buy * price;
        }

        total += remaining / minPrice;

        return (int) total;
    }
}
