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
  ListNode pivot = null;
  ListNode pivotNext = null;
  public ListNode reverseKGroup(ListNode head, int k) {

    int length = 0;
    ListNode resHead = null;

    ListNode cur = head;
    while (cur != null) {
      length++;
      cur = cur.next;
    }

    cur = head;

    ListNode prev = null;
    while (length >= k) {
      ListNode node = reverseK(cur, k);
      if (resHead == null) {
        resHead = pivot;
      } else {
        cur.next = pivotNext;
        prev.next = pivot;
      }

      length -= k;
      node.next = pivotNext;
      cur = pivotNext;
      prev = node;

    }

    return resHead;

  }

  public ListNode reverseK(ListNode node, int k) {

    if (k == 1) {
      pivot = node;
      pivotNext = node.next;
      return node;
    }

    ListNode nextNode = reverseK(node.next, k - 1);
    nextNode.next = node;
    node.next = null;

    return node;
  }
}


//solution 2 using map
class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {

        if(head == null){
            return head;
        }
      
        Map<Integer, List<ListNode>> map = new HashMap<>();

        ListNode pt = head;
        int count = 1;
        while(pt != null){
            List<ListNode> l = new ArrayList<>();
            for(int i = 0; i < k; i++){
                if(pt == null){
                    break;
                }
                ListNode temp = pt;
                pt = pt.next;
                temp.next = null;
                l.add(temp);
            }

            map.put(count++, l);
        }

        ListNode newHead = null;

        ListNode prevNode = null;
        for(Map.Entry<Integer, List<ListNode>> e : map.entrySet()){
            List<ListNode> l = e.getValue();
            
            if(l.size() == k){
                ListNode node = l.get(l.size() - 1);

                if(newHead == null){
                    newHead = node;
                }

                if(prevNode != null){
                    prevNode.next = node;
                }

                for(int i = l.size() - 2; i >= 0; i--){
                    ListNode temp = l.get(i);
                    node.next = temp;
                    node = temp;
                }

                prevNode = node;
            }else{

                ListNode node = l.get(0);

                if(newHead == null){
                    newHead = node;
                }

                if(prevNode != null){
                    prevNode.next = node;
                }

                for(int i = 1; i < l.size(); i++){
                    ListNode temp = l.get(i);
                    node.next = temp;
                    node = temp;
                }

                prevNode = node;

            }
        }

        return newHead;
    }

}
