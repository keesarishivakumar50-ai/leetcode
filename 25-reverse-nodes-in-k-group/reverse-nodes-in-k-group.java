class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode kprev = dummy;

        while(true){
            ListNode kth = kprev;
            for(int i = 0 ; i < k && kth != null ; i++){
                kth = kth.next;
            }
            if(kth == null) break;
            ListNode kNext = kth.next;

            ListNode prev = kNext;
            ListNode cur = kprev.next;
            while(cur != kNext){
                ListNode next = cur.next;
                cur.next = prev;
                prev = cur;
                cur = next;
            }
            ListNode temp = kprev.next;
            kprev.next = kth;
            kprev = temp;
        }
        return dummy.next;
    }
}