class Solution {
    private static final int[] DIRS = {-1, 0, 1, 0, -1};

    public boolean exist(char[][] board, String word) {
        int m = board.length;
        int n = board[0].length;

        // Pruning: ensure board has enough occurrences of each character in word
        int[] boardCount = new int[128];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                boardCount[board[i][j]]++;
            }
        }
        for (int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if (--boardCount[c] < 0) {
                return false;
            }
        }

        // Pruning: start from whichever end of word is rarer on the board
        if (boardCount[word.charAt(0)] > boardCount[word.charAt(word.length() - 1)]) {
            word = new StringBuilder(word).reverse().toString();
        }

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == word.charAt(0) && dfs(board, word, i, j, 0)) {
                    return true;
                }
            }
        }

        return false;
    }

    private boolean dfs(char[][] board, String word, int r, int c, int index) {
        if (index == word.length() - 1) {
            return true;
        }

        char saved = board[r][c];
        board[r][c] = '#'; // mark visited in-place

        for (int d = 0; d < 4; d++) {
            int nr = r + DIRS[d];
            int nc = c + DIRS[d + 1];

            if (nr >= 0 && nr < board.length && nc >= 0 && nc < board[0].length
                    && board[nr][nc] == word.charAt(index + 1)) {
                if (dfs(board, word, nr, nc, index + 1)) {
                    board[r][c] = saved;
                    return true;
                }
            }
        }

        board[r][c] = saved; // backtrack
        return false;
    }
}