public ArrayList<Integer> topoSort(int n, ArrayList<ArrayList<Integer>> adj) {
    ArrayList<Integer> result = new ArrayList<>();
    boolean[] visited = new boolean[n];
    for (int i = 0; i < n; i++) {
        if (!visited[i]) {
            dfs(i, visited, adj, result);
        }
    }
    Collections.reverse(result);
    return result;
}

private void dfs(int node, boolean[] visited, ArrayList<ArrayList<Integer>> adj, ArrayList<Integer> result) {
    visited[node] = true;
    for (int neighbor : adj.get(node)) {
        if (!visited[neighbor]) {
            dfs(neighbor, visited, adj, result);
        }
    }
    result.add(node);
}
