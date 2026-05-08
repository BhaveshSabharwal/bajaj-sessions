public List<List<Integer>> criticalConnections(int n, List<List<Integer>> connections) {
    List<Integer>[] graph = new ArrayList[n];
    for (int i = 0; i < n; i++) {
        graph[i] = new ArrayList<>();
    }

    for (List<Integer> conn : connections) {
        graph[conn.get(0)].add(conn.get(1));
        graph[conn.get(1)].add(conn.get(0));
    }

    int[] disc = new int[n];
    int[] low = new int[n];
    boolean[] visited = new boolean[n];
    List<List<Integer>> result = new ArrayList<>();

    dfs(0, -1, graph, disc, low, visited, result);
    return result;
}

private int time = 0;

private void dfs(int u, int parent, List<Integer>[] graph, int[] disc, int[] low,
        boolean[] visited, List<List<Integer>> result) {
    visited[u] = true;
    disc[u] = low[u] = time++;

    for (int v : graph[u]) {
        if (!visited[v]) {
            dfs(v, u, graph, disc, low, visited, result);
            low[u] = Math.min(low[u], low[v]);

            if (low[v] > disc[u]) {
                result.add(Arrays.asList(u, v));
            }
        } else if (v != parent) {
            low[u] = Math.min(low[u], disc[v]);
        }
    }
}
