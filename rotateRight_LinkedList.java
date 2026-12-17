class Solution {
    public ListNode rotateRight(ListNode head, int k) {
       if(head==null || head.next==null){
        return head;
       }
       int length=1;
       ListNode tail=head;
       while(tail.next!=null){
        length++;
        tail=tail.next;
       }
       k=k%length;
       if(k==0){
        return head;
       }
       int stepstonewtail=length-k-1;
       ListNode newtail=head;
       for(int i=0;i<stepstonewtail;i++){
        newtail=newtail.next;
       }
       ListNode newHead=newtail.next;
       tail.next=head;
       newtail.next=null;

       return newHead;
    }
}
