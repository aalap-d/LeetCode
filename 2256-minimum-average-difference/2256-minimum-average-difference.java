class Solution {
    public int minimumAverageDifference(int[] a) {
        int n = a.length;
        long tot = 0;
        for (int x : a) {
            tot += x;
        }

        long l = 0;
        long mn = Long.MAX_VALUE;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            l += a[i];
            long r = tot - l;
            long la = l / (i + 1);
            long ra = (i == n - 1) ? 0 : r / (n - i - 1);
            long d = Math.abs(la - ra);

            if (d < mn) {
                mn = d;
                ans = i;
            }
        }
        return ans;
    }
}