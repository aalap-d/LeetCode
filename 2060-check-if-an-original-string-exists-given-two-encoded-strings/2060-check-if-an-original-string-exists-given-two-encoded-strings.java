class Solution {
    char[] a, b;
    int m, n;
    boolean[][][] v;

    public boolean possiblyEquals(String s1, String s2) {
        a = s1.toCharArray();
        b = s2.toCharArray();
        m = a.length;
        n = b.length;
        v = new boolean[m + 1][n + 1][2001];
        return f(0, 0, 0);
    }

    boolean f(int i, int j, int d) {
        if (i == m && j == n) return d == 0;
        if (v[i][j][d + 1000]) return false;
        v[i][j][d + 1000] = true;

        if (d == 0) {
            if (i < m && j < n && a[i] == b[j] && !Character.isDigit(a[i])) {
                return f(i + 1, j + 1, 0);
            }
            if (i < m && Character.isDigit(a[i])) {
                int x = 0;
                for (int k = i; k < m && Character.isDigit(a[k]); k++) {
                    x = x * 10 + (a[k] - '0');
                    if (f(k + 1, j, x)) return true;
                }
                return false;
            }
            if (j < n && Character.isDigit(b[j])) {
                int x = 0;
                for (int k = j; k < n && Character.isDigit(b[k]); k++) {
                    x = x * 10 + (b[k] - '0');
                    if (f(i, k + 1, -x)) return true;
                }
                return false;
            }
            return false;
        }

        if (d > 0) {
            if (j == n) return false;
            if (Character.isDigit(b[j])) {
                int x = 0;
                for (int k = j; k < n && Character.isDigit(b[k]); k++) {
                    x = x * 10 + (b[k] - '0');
                    if (f(i, k + 1, d - x)) return true;
                }
                return false;
            }
            return f(i, j + 1, d - 1);
        }

        if (i == m) return false;
        if (Character.isDigit(a[i])) {
            int x = 0;
            for (int k = i; k < m && Character.isDigit(a[k]); k++) {
                x = x * 10 + (a[k] - '0');
                if (f(k + 1, j, d + x)) return true;
            }
            return false;
        }
        return f(i + 1, j, d + 1);
    }
}