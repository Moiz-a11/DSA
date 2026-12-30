// Day 10: Merge Two Sorted Lists
// Topic: Linked List
//
// Problem: Given the heads of two sorted linked lists, merge them
// into one sorted list by splicing together the existing nodes,
// and return the merged list's head.
//
// Example: 1 -> 2 -> 4  and  1 -> 3 -> 4  become  1 -> 1 -> 2 -> 3 -> 4 -> 4
//          (empty)      and  (empty)       become  (empty)
//          (empty)      and  0             become  0
//
// Approach (dummy node + tail pointer, iterative):
// Start with a dummy node so the head never needs a special case,
// and keep tail pointing at the last node already placed. While
// both lists have nodes left, attach the smaller head to tail and
// advance that list. When one list runs out, attach the rest of
// the other list in one go - it is already sorted. The answer is
// dummy.next.
//
// Time Complexity: O(n + m) - every node is visited exactly once.
// Space Complexity: O(1) - existing nodes are reused, only the
// dummy node and tail pointer are extra.
public class MergeTwoSortedLists {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int val) {
            this.val = val;
        }
    }

    public static ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (list1 != null && list2 != null) {
            if (list1.val <= list2.val) {
                tail.next = list1;
                list1 = list1.next;
            } else {
                tail.next = list2;
                list2 = list2.next;
            }
            tail = tail.next;
        }

        // One list is exhausted; the other's remainder is already sorted.
        tail.next = (list1 != null) ? list1 : list2;

        return dummy.next;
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
        System.out.println(show(mergeTwoLists(build(1, 2, 4), build(1, 3, 4)))); // 1 -> 1 -> 2 -> 3 -> 4 -> 4
        System.out.println(show(mergeTwoLists(build(), build())));               // (empty)
        System.out.println(show(mergeTwoLists(build(), build(0))));              // 0
        System.out.println(show(mergeTwoLists(build(-5, 1), build(-3, 2, 9))));  // -5 -> -3 -> 1 -> 2 -> 9
    }
}
