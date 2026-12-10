class Solution {
    public int[] arrayChange(int[] a, int[][] o) {
        Map<Integer, Integer> m = new HashMap<>();
        for (int i = 0; i < a.length; i++) {
            m.put(a[i], i);
        }
        for (int[] p : o) {
            int i = m.get(p[0]);
            a[i] = p[1];
            m.remove(p[0]);
            m.put(p[1], i);
        }
        return a;
    }
}