class Solution {
    public int longestSubarray(int[] a) {
        int n = a.length;
        if (n <= 2) {
            return n;
        }

        int[] l = new int[n];
        int[] r = new int[n];
        l[0] = 1;
        r[n - 1] = 1;

        int ans = 1;
        for (int i = 1; i < n; i++) {
            l[i] = a[i] >= a[i - 1] ? l[i - 1] + 1 : 1;
            ans = Math.max(ans, l[i]);
        }

        for (int i = n - 2; i >= 0; i--) {
            r[i] = a[i] <= a[i + 1] ? r[i + 1] + 1 : 1;
        }

        ans = Math.max(ans, Math.max(1 + r[1], l[n - 2] + 1));

        for (int i = 1; i < n - 1; i++) {
            if (a[i - 1] <= a[i + 1]) {
                ans = Math.max(ans, l[i - 1] + 1 + r[i + 1]);
            } else {
                ans = Math.max(ans, Math.max(l[i - 1] + 1, 1 + r[i + 1]));
            }
        }

        return ans;
    }
}