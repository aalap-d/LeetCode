import java.util.Arrays;

class Solution {
    public long maxProduct(int[] a) {
        Arrays.sort(a);
        int n = a.length;
        long m = 100000L;

        long c1 = m * a[n - 1] * a[n - 2];
        long c2 = m * a[0] * a[1];
        long c3 = -m * a[0] * a[n - 1];

        return Math.max(c1, Math.max(c2, c3));
    }
}