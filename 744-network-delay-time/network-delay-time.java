class Solution {
    public int networkDelayTime(int[][] times, int n, int k) {
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> Integer.compare(a[1], b[1]));
        List<List<int[]>> graph = new ArrayList<>();
        for (int i = 0; i <= n; i++) {
            graph.add(new ArrayList<>());
        }

        int[] dist = new int[n + 1];
        for (int[] t : times) {
            int u = t[0];
            int v = t[1];
            int w = t[2];
            graph.get(u).add(new int[] {v, w});
        }
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[k] = 0;
        pq.offer(new int[] {k, 0});
        while (!pq.isEmpty()) {
            int[] curr = pq.poll();
            int node = curr[0];
            int d = curr[1];
            if (d > dist[node]) {
                continue;
            }
            for (int[] nei : graph.get(node)) {
                int adj = nei[0];
                int w = nei[1];
                if (dist[node] + w < dist[adj]) {
                    dist[adj] = dist[node] + w;
                    pq.offer(new int[] {adj, dist[adj]});
                }
            }
        }
        int m = 0;
        for (int i = 1; i <= n; i++) {
            if (dist[i] == Integer.MAX_VALUE) {
                return -1;
            }
            m = Math.max(m, dist[i]);
        }
        return m;
    }
}
