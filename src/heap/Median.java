package heap;

import java.util.PriorityQueue;

public class Median {
    PriorityQueue<Integer> minHeap;
    PriorityQueue<Integer> maxHeap;

    public Median() {
        minHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(a, b));
        maxHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(b, a));
    }

    public static void main(String[] args) {
        Median m = new Median();
        m.add(3);
        m.add(4);
        System.out.println(m.getMedian());
        m.add(6);
        m.add(8);
        m.add(5);
        m.add(1);
        m.add(3);
        System.out.println(m.getMedian());
    }

    public void add(int k) {
        if (maxHeap.isEmpty() || k <= maxHeap.peek()) {
            maxHeap.add(k);
        } else {
            minHeap.add(k);
        }
        if (maxHeap.size() > minHeap.size() + 1) {
            minHeap.add(maxHeap.poll());
        } else if (minHeap.size() > maxHeap.size() + 1) {
            maxHeap.add(minHeap.poll());
        }
    }

    public double getMedian() {
        if (maxHeap.isEmpty()) {
            throw new IllegalStateException("No elements added");
        }
        if (minHeap.size() == maxHeap.size())
            return ((double) minHeap.peek() + maxHeap.peek()) / 2;
        else
            return minHeap.size() > maxHeap.size() ? minHeap.peek() : maxHeap.peek();
    }
}
