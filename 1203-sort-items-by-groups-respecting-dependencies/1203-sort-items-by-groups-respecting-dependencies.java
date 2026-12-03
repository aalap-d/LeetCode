import java.util.*;

class Solution {
    public int[] sortItems(int n, int m, int[] g, List<List<Integer>> b) {
        int gid = m;
        for (int i = 0; i < n; i++) {
            if (g[i] == -1) {
                g[i] = gid++;
            }
        }

        List<List<Integer>> ig = new ArrayList<>();
        int[] id = new int[n];
        for (int i = 0; i < n; i++) {
            ig.add(new ArrayList<>());
        }

        List<List<Integer>> gg = new ArrayList<>();
        int[] gd = new int[gid];
        for (int i = 0; i < gid; i++) {
            gg.add(new ArrayList<>());
        }

        for (int c = 0; c < n; c++) {
            for (int p : b.get(c)) {
                ig.get(p).add(c);
                id[c]++;

                if (g[c] != g[p]) {
                    gg.get(g[p]).add(g[c]);
                    gd[g[c]]++;
                }
            }
        }

        List<Integer> io = ts(ig, id);
        List<Integer> go = ts(gg, gd);

        if (io.isEmpty() || go.isEmpty()) {
            return new int[0];
        }

        Map<Integer, List<Integer>> og = new HashMap<>();
        for (int item : io) {
            og.computeIfAbsent(g[item], k -> new ArrayList<>()).add(item);
        }

        int[] res = new int[n];
        int idx = 0;
        for (int grp : go) {
            List<Integer> list = og.getOrDefault(grp, new ArrayList<>());
            for (int item : list) {
                res[idx++] = item;
            }
        }

        return res;
    }

    private List<Integer> ts(List<List<Integer>> adj, int[] deg) {
        List<Integer> res = new ArrayList<>();
        Queue<Integer> q = new LinkedList<>();
        for (int i = 0; i < deg.length; i++) {
            if (deg[i] == 0) {
                q.offer(i);
            }
        }

        while (!q.isEmpty()) {
            int u = q.poll();
            res.add(u);
            for (int v : adj.get(u)) {
                if (--deg[v] == 0) {
                    q.offer(v);
                }
            }
        }

        return res.size() == adj.size() ? res : new ArrayList<>();
    }
}