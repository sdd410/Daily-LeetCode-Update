package linkedlist;

import common.ListNode;

/*
* 83. Remove Duplicates from Sorted List

Given the head of a sorted linked list, remove duplicates so each element appears only once.
Return the updated list.*/

public class RemoveDuplicatesFromSortedList {
    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) return null;
        ListNode curr = head;
        while (curr.next != null) {
            if (curr.val == curr.next.val) {
                curr.next = curr.next.next;
            } else {
                curr = curr.next;
            }
        }
        return head;
    }
}
