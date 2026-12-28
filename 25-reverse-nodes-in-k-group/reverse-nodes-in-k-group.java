class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode start = dummy;

        while(true){
            ListNode kth = start;
            for(int i = 0 ; i < k && kth != null ; i++){
                kth = kth.next;
            }
            if(kth == null) break;
            ListNode last = kth.next;

            ListNode prev = last;
            ListNode cur = start.next;
            while(cur != last){
                ListNode next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }
            ListNode temp = start.next;
            start.next = kth;
            start = temp;
        }
        return dummy.next;
    }
}