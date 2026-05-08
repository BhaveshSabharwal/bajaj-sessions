public Node cloneGraph(Node node) {
    if (node == null) {
        return null;
    }
    Map<Node, Node> map = new HashMap<>();
    return dfs(node, map);
}

private Node dfs(Node node, Map<Node, Node> map) {
    if (map.containsKey(node)) {
        return map.get(node);
    }
    Node clonedNode = new Node(node.val);
    map.put(node, clonedNode);
    for (Node neighbor : node.neighbors) {
        clonedNode.neighbors.add(dfs(neighbor, map));
    }
    return clonedNode;
}
