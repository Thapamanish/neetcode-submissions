/*
I will create a List<List>>

*/

class Solution {
    public List<List<String>> solveNQueens(int n) {
        Set<Integer> col = new HashSet<>();
        Set<Integer> posDiag = new HashSet<>(); // r + c
        Set<Integer> negDiag = new HashSet<>(); // r - c

        List<List<String>> ans = new ArrayList<>();
        char[][] board = new char[n][n];

        for (char[] row : board) {
            Arrays.fill(row, '.');
        }

        backtrack(board, 0, col, posDiag, negDiag, ans);
        return ans;
    }

    public void backtrack(char[][] board, int r, Set<Integer> col, Set<Integer> posDiag,
        Set<Integer> negDiag, List<List<String>> ans) {
        if (r == board.length) {
            List<String> res = new ArrayList<>();
            for (char[] row : board) {
                res.add(String.valueOf(row));
            }
            ans.add(new ArrayList<>(res));
        }

        for (int c = 0; c < board[0].length; c++) {
            if (col.contains(c) || posDiag.contains(r + c) || negDiag.contains(r - c))
                continue;
            col.add(c);
            posDiag.add(r + c);
            negDiag.add(r - c);
            board[r][c] = 'Q';

            backtrack(board, r + 1, col, posDiag, negDiag, ans);
            col.remove(c);
            posDiag.remove(r + c);
            negDiag.remove(r - c);
            board[r][c] = '.';
        }
    }
}
