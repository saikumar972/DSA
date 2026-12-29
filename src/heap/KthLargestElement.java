package heap;

import java.util.PriorityQueue;

class KthLargestElement {

    private final int k;
    private final PriorityQueue<Integer> minHeap;

    public KthLargestElement(int k, int[] nums) {
        this.k = k;
        minHeap = new PriorityQueue<>();
        for (int n : nums) {
            minHeap.offer(n);
            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
    }

    public static void main(String[] args) {
        KthLargestElement obj = new KthLargestElement(3, new int[] { 1, 2, 3, 3 });
        System.out.println(obj.add(3));
        System.out.println(obj.add(5));
        System.out.println(obj.add(6));
        System.out.println(obj.add(7));
        System.out.println(obj.add(8));
    }

    public int add(int val) {
        minHeap.offer(val);
        if (minHeap.size() > k) {
            minHeap.poll();
        }
        return minHeap.peek();
    }
}