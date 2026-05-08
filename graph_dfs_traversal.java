public void dfs(int start, List<Integer>[] graph) {
    boolean[] visited = new boolean[graph.length];
    dfsHelper(start, graph, visited);
}

private void dfsHelper(int node, List<Integer>[] graph, boolean[] visited) {
    visited[node] = true;
    System.out.print(node + " ");

    for (int neighbor : graph[node]) {
        if (!visited[neighbor]) {
            dfsHelper(neighbor, graph, visited);
        }
    }
}
