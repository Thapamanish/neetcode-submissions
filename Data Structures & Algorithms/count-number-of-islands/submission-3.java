class Solution {
    public int numIslands(char[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] visited = new boolean[m][n];

        Deque<int[]> queue = new ArrayDeque<>();

        int[][] dirs = {{1, 0}, {-1, 0}, {0, -1}, {0, 1}};
        int count = 0;

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (visited[i][j] == false && grid[i][j] == '1') {
                    visited[i][j] = true;
                    queue.offer(new int[] {i, j});
                    count++;
                }

                while (!queue.isEmpty()) {
                    int[] curr = queue.poll();
                    int x = curr[0];
                    int y = curr[1];

                    for (int[] dir : dirs) {
                        int new_x = x + dir[0];
                        int new_y = y + dir[1];
                        if (new_x >= 0 && new_y >= 0 && new_x < m && new_y < n
                            && visited[new_x][new_y] == false && grid[new_x][new_y] == '1') {
                            visited[new_x][new_y] = true;
                            queue.offer(new int[] {new_x, new_y});
                        }
                    }
                }
            }
        }
        return count;
    }
}
