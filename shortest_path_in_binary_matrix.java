public int shortestPathBinaryMatrix(int[][] grid) {
    if (grid == null || grid.length == 0 || grid[0][0] == 1)
        return -1;

    int n = grid.length;
    int[][] dist = new int[n][n];
    for (int[] row : dist)
        Arrays.fill(row, -1);

    Queue<int[]> queue = new LinkedList<>();
    queue.add(new int[] { 0, 0 });
    dist[0][0] = 1;

    int[][] directions = { { -1, -1 }, { -1, 0 }, { -1, 1 }, { 0, -1 }, { 0, 1 }, { 1, -1 }, { 1, 0 }, { 1, 1 } };

    while (!queue.isEmpty()) {
        int[] curr = queue.poll();
        int x = curr[0], y = curr[1];

        if (x == n - 1 && y == n - 1)
            return dist[x][y];

        for (int[] dir : directions) {
            int nx = x + dir[0];
            int ny = y + dir[1];

            if (nx >= 0 && nx < n && ny >= 0 && ny < n && grid[nx][ny] == 0 && dist[nx][ny] == -1) {
                dist[nx][ny] = dist[x][y] + 1;
                queue.add(new int[] { nx, ny });
            }
        }
    }

    return dist[n - 1][n - 1];
}
