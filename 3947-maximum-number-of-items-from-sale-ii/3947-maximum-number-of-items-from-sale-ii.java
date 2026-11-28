import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        long m = Long.MAX_VALUE;
        int maxFactor = 0;
        for (int[] item : items) {
            m = Math.min(m, item[1]);
            maxFactor = Math.max(maxFactor, item[0]);
        }
        if (m > budget) {
            return 0;
        }

        // Count how many items have each factor
        int[] freq = new int[maxFactor + 1];
        for (int[] item : items) {
            freq[item[0]]++;
        }

        // multCount[f] = total items whose factor is a multiple of f
        int[] multCount = new int[maxFactor + 1];
        for (int f = 1; f <= maxFactor; f++) {
            if (freq[f] > 0) {
                for (int mult = f; mult <= maxFactor; mult += f) {
                    multCount[f] += freq[mult];
                }
            }
        }

        // Sort items by price ascending
        Arrays.sort(items, (a, b) -> Integer.compare(a[1], b[1]));

        long rem = budget;
        long ans = 0;
        for (int[] item : items) {
            long p = item[1];
            if (p >= 2 * m || rem < p) {
                break;
            }
            int c = multCount[item[0]] - 1;
            if (c <= 0) {
                continue;
            }
            long take = Math.min(c, rem / p);
            ans += take * 2;
            rem -= take * p;
        }

        ans += rem / m;
        return (int) ans;
    }
}