public List<List<Integer>> spiralOrder(int[][] matrix) {
    List<List<Integer>> result = new ArrayList<>();
    if (matrix.length == 0)
        return result;

    int top = 0, bottom = matrix.length - 1, left = 0, right = matrix[0].length - 1;

    while (top <= bottom && left <= right) {
        for (int j = left; j <= right; j++) {
            result.get(result.size() - 1).add(matrix[top][j]);
        }
        top++;

        for (int i = top; i <= bottom; i++) {
            result.get(result.size() - 1).add(matrix[i][right]);
        }
        right--;

        if (top <= bottom) {
            for (int j = right; j >= left; j--) {
                result.get(result.size() - 1).add(matrix[bottom][j]);
            }
            bottom--;
        }

        if (left <= right) {
            for (int i = bottom; i >= top; i--) {
                result.get(result.size() - 1).add(matrix[i][left]);
            }
            left++;
        }

        result.add(new ArrayList<>());
    }

    return result;
}
