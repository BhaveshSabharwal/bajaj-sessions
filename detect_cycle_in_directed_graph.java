public boolean isCyclic(int n, ArrayList<ArrayList<Integer>> adj) {
    int[] color = new int[n];
    for (int i = 0; i < n; i++) {
        if (color[i] == 0 && dfs(i, color, adj)) {
            return true;
        }
    }
    return false;
}

private boolean dfs(int node, int[] color, ArrayList<ArrayList<Integer>> adj) {
    color[node] = 1;
    for (int neighbor : adj.get(node)) {
        if (color[neighbor] == 1) {
            return true;
        }
        if (color[neighbor] == 0 && dfs(neighbor, color, adj)) {
            return true;
        }
    }
    color[node] = 2;
    return false;
}
