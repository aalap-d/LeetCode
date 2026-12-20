import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public long subArrayRanges(int[] a) {
        int n = a.length;
        long s = 0;
        Deque<Integer> t = new ArrayDeque<>();

        for (int i = 0; i <= n; i++) {
            while (!t.isEmpty() && (i == n || a[t.peek()] >= a[i])) {
                int j = t.pop();
                long l = t.isEmpty() ? -1 : t.peek();
                s -= (long) a[j] * (j - l) * (i - j);
            }
            t.push(i);
        }

        t.clear();
        for (int i = 0; i <= n; i++) {
            while (!t.isEmpty() && (i == n || a[t.peek()] <= a[i])) {
                int j = t.pop();
                long l = t.isEmpty() ? -1 : t.peek();
                s += (long) a[j] * (j - l) * (i - j);
            }
            t.push(i);
        }

        return s;
    }
}