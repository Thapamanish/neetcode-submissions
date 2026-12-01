class Solution {
    public int orangesRotting(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int fresh = 0;

        Deque<int[]> queue = new ArrayDeque<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 1)
                    fresh++;
                else if (grid[i][j] == 2)
                    queue.offer(new int[] {i, j});
            }
        }

        int time = 0;
        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty() && fresh > 0) {
            int size = queue.size();
            time++;
            while (size > 0) {
                int[] curr = queue.poll();
                size--;

                for (int[] dir : dirs) {
                    int newRow = curr[0] + dir[0];
                    int newCol = curr[1] + dir[1];

                    if (newRow < 0 || newCol < 0 || newRow >= m || newCol >= n
                        || grid[newRow][newCol] != 1)
                        continue;
                    fresh--;
                    grid[newRow][newCol] = 2;
                    queue.offer(new int[] {newRow, newCol});
                }
            }
        }

        return fresh == 0 ? time : -1;
    }
}
