/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode insertionSortList(ListNode head) {
       int  count=0;
        ListNode temp = head;
        while(temp!=null){
            count++;
            temp = temp.next;
        }
        int[] a = new int[count];
        temp= head;
        int i = 0;
        while(i<count && temp!=null){
            a[i] = temp.val  ;
            i++;
            temp = temp.next;
        }
        Arrays.sort(a);
        temp = head;
        i = 0;
        while(i<count&& temp!=null){
            temp.val = a[i];
            i++;
            temp = temp.next;
        }
        return head;
    }
}