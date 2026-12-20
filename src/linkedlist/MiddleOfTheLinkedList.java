package linkedlist;

import common.ListNode;

/*
876. Middle of the Linked List

Given the head of a singly linked list, return its middle node.

If there are two middles, return the second one.

        Example 1:
Input: [1,2,3,4,5] → Output: [3,4,5]

Example 2:
Input: [1,2,3,4,5,6] → Output: [4,5,6]
*/

public class MiddleOfTheLinkedList {
    public ListNode middleNode(ListNode head) {
        if (head == null || head.next == null) {
            return head;
        }
        ListNode slow = head;
        ListNode fastJump = head;
        while (fastJump != null && fastJump.next != null) {
            slow = slow.next;
            fastJump = fastJump.next.next;
        }
        return slow;
    }
}
