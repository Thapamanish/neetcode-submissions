class CountSquares {
    record Point(int x, int y) {}
    Map<Point, Integer> freq = new HashMap<>();
    public CountSquares() {}

    public void add(int[] point) {
        Point curr = new Point(point[0], point[1]);
        freq.put(curr, freq.getOrDefault(curr, 0) + 1);
    }

    public int count(int[] point) {
        int ans = 0;

        for (Map.Entry<Point, Integer> entry : freq.entrySet()) {
            Point curr = entry.getKey();

            if (curr.x == point[0]) {
                int side = Math.abs(curr.y - point[1]);
                if (side == 0)
                    continue;

                for (int dir = -1; dir <= 1; dir += 2) {
                    int otherX = point[0] + dir * side;
                    int sameRow = freq.getOrDefault(new Point(otherX, point[1]), 0);
                    int otherRow = freq.getOrDefault(new Point(otherX, curr.y), 0);
                    ans += entry.getValue() * sameRow * otherRow;
                }
            }
        }

        return ans;
    }
}
