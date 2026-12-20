package linkedlist;

import common.ListNode;

/*
141. Linked List Cycle

Given the head of a linked list, check if it contains a cycle (a node that can be reached again by following next).

Return:

true → if a cycle exists

false → otherwise
* */

public class LinkedListCycle {
    public boolean hasCycle(ListNode head) {
        if (head == null || head.next == null) {
            return false;
        }
        ListNode slow = head;
        ListNode fastPointer = head;
        while (fastPointer.next != null
                && fastPointer.next.next != null) {
            slow = slow.next;
            fastPointer = fastPointer.next.next;
            if (slow == fastPointer) {
                return true;
            }
        }
        return false;
    }
}
