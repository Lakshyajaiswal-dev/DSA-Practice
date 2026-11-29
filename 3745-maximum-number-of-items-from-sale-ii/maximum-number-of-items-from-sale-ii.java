
import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;
        int maxFactor = 0;
        int minPrice = Integer.MAX_VALUE;

        int[] freq = new int[n + 1];

        // Count factors and find minimum price
        for (int[] item : items) {
            freq[item[0]]++;
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        // Count how many items each factor can unlock
        int[] gain = new int[maxFactor + 1];

        for (int i = 1; i <= maxFactor; i++) {
            int total = 0;

            for (int j = i; j <= maxFactor; j += i) {
                total += freq[j];
            }

            gain[i] = total - 1;
        }

        // Group bonus opportunities by price
        TreeMap<Integer, Long> map = new TreeMap<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            if (price >= 2L * minPrice || gain[factor] <= 0) {
                continue;
            }

            map.put(price,
                map.getOrDefault(price, 0L) + gain[factor]);
        }

        long remaining = budget;
        long answer = 0;

        // Buy the cheapest bonus opportunities first
        for (Map.Entry<Integer, Long> entry : map.entrySet()) {

            int price = entry.getKey();
            long capacity = entry.getValue();

            long buy = Math.min(capacity, remaining / price);

            answer += 2L * buy;
            remaining -= buy * price;
        }

        // Use remaining budget for cheapest items
        answer += remaining / minPrice;

        return (int) answer;
    }
}
