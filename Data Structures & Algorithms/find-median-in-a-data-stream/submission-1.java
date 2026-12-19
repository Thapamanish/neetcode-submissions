class MedianFinder {
    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;
    public MedianFinder() {
        minHeap = new PriorityQueue<>();
        maxHeap = new PriorityQueue<>((a, b) -> Integer.compare(b, a));
    }

    public void addNum(int num) {
        if (maxHeap.isEmpty() || maxHeap.peek() > num)
            maxHeap.offer(num);
        else
            minHeap.offer(num);

        if (minHeap.size() - maxHeap.size() > 1) {
            maxHeap.offer(minHeap.poll());
        } else if (maxHeap.size() - minHeap.size() > 1) {
            minHeap.offer(maxHeap.poll());
        }

    }

    public double findMedian() {
        int x = minHeap.size();
        int y = maxHeap.size();

        if (x > y)
            return minHeap.peek();
        else if (x < y)
            return maxHeap.peek();
        else
            return (double) (minHeap.peek() + maxHeap.peek()) / 2;
    }
}
