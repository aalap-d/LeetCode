class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mp) {
        boolean[][] ok = new boolean[128][128];
        for (int i = 0; i < 128; i++) {
            ok[i][i] = true;
        }
        for (char[] p : mp) {
            ok[p[0]][p[1]] = true;
        }

        int n = s.length();
        int m = sub.length();
        for (int i = 0; i <= n - m; i++) {
            int j = 0;
            while (j < m && ok[sub.charAt(j)][s.charAt(i + j)]) {
                j++;
            }
            if (j == m) {
                return true;
            }
        }
        return false;
    }
}