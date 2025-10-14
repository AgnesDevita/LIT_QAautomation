public class ListNode {
    public int val;
    public ListNode next;

    public ListNode(int val) {
        this.val = val;
    }

    public ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }

    public static int count(ListNode head) {
        int c = 0;
        for (ListNode cur = head; cur != null; cur = cur.next) {
            c++;
        }
        return c;
    }

    public static int countRec(ListNode head) {
        return (head == null) ? 0 : 1 + countRec(head.next);
    }
}
