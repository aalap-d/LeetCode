import java.util.*;

class Solution {
    public int[][] validArrangement(int[][] p) {
        Map<Integer, Deque<Integer>> g = new HashMap<>();
        Map<Integer, Integer> d = new HashMap<>();

        for (int[] e : p) {
            g.computeIfAbsent(e[0], k -> new ArrayDeque<>()).add(e[1]);
            d.put(e[0], d.getOrDefault(e[0], 0) + 1);
            d.put(e[1], d.getOrDefault(e[1], 0) - 1);
        }

        int s = p[0][0];
        for (int k : d.keySet()) {
            if (d.get(k) == 1) {
                s = k;
                break;
            }
        }

        List<int[]> res = new ArrayList<>();
        dfs(s, g, res);
        Collections.reverse(res);
        return res.toArray(new int[p.length][2]);
    }

    private void dfs(int u, Map<Integer, Deque<Integer>> g, List<int[]> res) {
        Deque<Integer> q = g.get(u);
        while (q != null && !q.isEmpty()) {
            int v = q.poll();
            dfs(v, g, res);
            res.add(new int[]{u, v});
        }
    }
}