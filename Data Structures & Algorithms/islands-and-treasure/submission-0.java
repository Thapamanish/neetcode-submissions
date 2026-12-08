class Solution {
    public void islandsAndTreasure(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        Deque<int[]> queue = new ArrayDeque<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0)
                    queue.offer(new int[]{i, j, 0});
            }
        }

        int[][] dirs = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        while (!queue.isEmpty()) {
            int size = queue.size();
            while (size > 0) {
                int[] curr = queue.poll();
            
                int x = curr[0];
                int y = curr[1];
                int count = curr[2];
                size--;
                for(int[] dir: dirs){
                    int newX = x + dir[0];
                    int newY = y + dir[1];
                    int newCount = count + 1;

                    if(newX < 0 || newY < 0 || newX >= m || newY >= n || grid[newX][newY] != Integer.MAX_VALUE) continue;

                    grid[newX][newY] = newCount;
                    queue.offer(new int[]{newX, newY, newCount});

                }
            }
        }
    }
}
