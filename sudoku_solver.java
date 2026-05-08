public void solveSudoku(char[][] board) {
    backtrack(board, 0, 0);
}

private boolean backtrack(char[][] board, int row, int col) {
    if (row == 9)
        return true;

    int nextRow = col == 8 ? row + 1 : row;
    int nextCol = col == 8 ? 0 : col + 1;

    if (board[row][col] != '.') {
        return backtrack(board, nextRow, nextCol);
    }

    for (char c = '1'; c <= '9'; c++) {
        if (isValid(board, row, col, c)) {
            board[row][col] = c;
            if (backtrack(board, nextRow, nextCol))
                return true;
            board[row][col] = '.';
        }
    }

    return false;
}

private boolean isValid(char[][] board, int row, int col, char c) {
    for (int i = 0; i < 9; i++) {
        if (board[row][i] == c)
            return false;
        if (board[i][col] == c)
            return false;
        if (board[3 * (row / 3) + i / 3][3 * (col / 3) + i % 3] == c)
            return false;
    }
    return true;
}
