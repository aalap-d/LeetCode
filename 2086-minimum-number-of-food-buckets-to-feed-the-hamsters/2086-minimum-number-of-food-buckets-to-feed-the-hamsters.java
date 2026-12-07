class Solution {
    public int minimumBuckets(String h) {
        int n = h.length();
        int c = 0;
        for (int i = 0; i < n; i++) {
            if (h.charAt(i) == 'H') {
                if (i + 1 < n && h.charAt(i + 1) == '.') {
                    c++;
                    i += 2;
                } else if (i > 0 && h.charAt(i - 1) == '.') {
                    c++;
                } else {
                    return -1;
                }
            }
        }
        return c;
    }
}