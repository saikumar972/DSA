package heap;

import java.util.PriorityQueue;

class ListNode {
    int val;
    ListNode next;

    public ListNode(int val) {
        this.val = val;
    }
}

public class MergeSortedLinkedList {

    public static void main(String[] args) {

        // List 1: 1 -> 4 -> 5
        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(4);
        head1.next.next = new ListNode(5);

        // List 2: 1 -> 3 -> 4
        ListNode head2 = new ListNode(1);
        head2.next = new ListNode(3);
        head2.next.next = new ListNode(4);

        // List 3: 2 -> 6
        ListNode head3 = new ListNode(2);
        head3.next = new ListNode(6);

        ListNode[] lists = { head1, head2, head3 };

        ListNode result = function(lists);

        while (result != null) {
            System.out.print(result.val + " -> ");
            result = result.next;
        }

        System.out.println("null");
    }

    public static ListNode function(ListNode[] lists) {

        // Implement Min Heap logic here
        PriorityQueue<ListNode> minHeap = new PriorityQueue<>(
                (a, b) -> Integer.compare(a.val, b.val));

        // insert head
        for (ListNode node : lists) {
            if (node != null)
                minHeap.add(node);
        }

        // intitliaze the dummy node
        ListNode dummy = new ListNode(1);
        ListNode curr = dummy;

        // logic
        while (!minHeap.isEmpty()) {
            ListNode k = minHeap.remove();
            curr.next = k;
            curr = curr.next;
            if (k.next != null) {
                minHeap.add(k.next);
            }
        }

        return dummy.next;
    }
}