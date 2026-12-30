package com.company;

import java.util.*;
import java.util.stream.Collectors;

public class Main {

    public static class ListNode {
      int val;
      ListNode next;

      ListNode() {};
      ListNode(int val) { this.val = val; }
      ListNode(int val, ListNode next) { this.val = val; this.next = next; }
    }

    public static void main(String[] args) {
        ListNode l1 = new ListNode(9, new ListNode(9, new ListNode(9)));
        ListNode l2 = new ListNode(9, new ListNode(9, new ListNode(9)));
        outputList(addTwoNumbers(l1, l2));
    }

    public static void outputList(ListNode linkedList){
        ListNode current = linkedList;
        while(current != null){
            System.out.println(current.val);
            current = current.next;
        }
    }

    /* Given two base 10 numbers in reverse digit order, provided as linked lists
    calculate their sum

    for example 843 + 201 =>
                3 -> 4 -> 8
                1 -> 0 -> 2

                Should output

                4 -> 4 -> 0 -> 1
     */
    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode current1 = l1;
        ListNode current2 = l2;
        ListNode result = new ListNode(0);
        ListNode currentResult = result;
        int carry = 0;

        while(current1 != null || current2 != null){
            int val1 = 0;
            int val2 = 0;

            if(current1 != null) val1 = current1.val;
            if(current2 != null) val2 = current2.val;

            int sum = val1 + val2 + carry;
            int remainder = sum % 10;
            carry = sum / 10;

            currentResult.next = new ListNode(remainder);

            if(current1 != null) current1 = current1.next;
            if(current2 != null) current2 = current2.next;
            currentResult = currentResult.next;
        }

        if(carry != 0){
            currentResult.next = new ListNode(carry);
        }

        return result.next;
    }


}
