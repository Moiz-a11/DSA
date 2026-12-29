// Day 9: Reverse Linked List
// Topic: Linked List
//
// Problem: Given the head of a singly linked list, reverse the list
// and return the reversed list's head.
//
// Example: 1 -> 2 -> 3 -> 4 -> 5  becomes  5 -> 4 -> 3 -> 2 -> 1
//          1 -> 2                 becomes  2 -> 1
//          (empty list)           stays    (empty list)
//
// Approach (three pointers, iterative):
// Walk the list once keeping prev (the already-reversed part), curr
// (the node being flipped) and next (saved before overwriting the
// link, otherwise the rest of the list is lost). At each step point
// curr.next back to prev, then advance prev and curr. When curr
// becomes null, prev is the new head.
//
// Time Complexity: O(n) - every node is visited exactly once.
// Space Complexity: O(1) - only three pointer variables.
public class ReverseLinkedList {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode reverseList(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode next = curr.next; // save before overwriting
            curr.next = prev;          // flip the link
            prev = curr;               // advance prev
            curr = next;               // advance curr
        }

        return prev;
    }

    private static ListNode build(int... values) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;
        for (int value : values) {
            tail.next = new ListNode(value);
            tail = tail.next;
        }
        return dummy.next;
    }

    private static String show(ListNode head) {
        StringBuilder sb = new StringBuilder();
        for (ListNode node = head; node != null; node = node.next) {
            if (sb.length() > 0) {
                sb.append(" -> ");
            }
            sb.append(node.val);
        }
        return sb.length() == 0 ? "(empty)" : sb.toString();
    }

    public static void main(String[] args) {
        System.out.println(show(reverseList(build(1, 2, 3, 4, 5)))); // 5 -> 4 -> 3 -> 2 -> 1
        System.out.println(show(reverseList(build(1, 2))));          // 2 -> 1
        System.out.println(show(reverseList(build())));              // (empty)
        System.out.println(show(reverseList(build(7))));             // 7
    }
}
