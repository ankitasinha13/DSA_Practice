class Solution {
    public ListNode partition(ListNode head, int x) {
        ListNode small=new ListNode(0);
        ListNode large=new ListNode(0);

        ListNode smalltail=small;
        ListNode largetail=large;
        while(head!=null){
            if(head.val<x){
                smalltail.next=head;
                smalltail=smalltail.next;
            }else{
                largetail.next=head;
                largetail=largetail.next;
            }
            head=head.next;
        }
        largetail.next=null;
        smalltail.next=large.next;

        return small.next;
    }
}
