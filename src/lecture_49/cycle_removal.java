package lecture_49;


import lecture_46.LinkedList;
import lecture_47.Linked_list_cycle;

public class cycle_removal {
    public class Node {
        int val;
        Node next;
    }
   private Node head;
    private int size;
    private Node tail;

    public void addfirst(int item){
        Node nn=new Node();
        nn.val=item;
        if(size==0){
            head=nn;
            tail=nn;
            size++;
        }
        else{
            nn.next=head;
            head=nn;
            size++;
        }
    }
    public void addend(int item){
        if(size==0){
            addfirst(item);
        }
        else {
            Node n = new Node();
            n.val=item;
            tail.next=n;
            tail=n;
            size++;
        }
    }
    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+"->");
            temp=temp.next;
        }
        System.out.println(".");
    }
    private Node getnode(int k)throws Exception {
        if (k < 0 || k >= size) {
            throw new Exception("out of index");
        }
        Node temp = head;
        for (int i = 0; i < k; i++) {
            temp = temp.next;
        }
        return temp;
    }
    public void getcycle()throws Exception{
        Node nn=getnode(2);
        tail.next=nn;
    }
    public Node hasCycle(Node head) {
        Node slow=head;
        Node fast=head;
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
            if(slow==fast){
                return slow;
            }
        }
        return null;
    }
    public void removal(){
        Node meet=hasCycle(head);
        if(meet==null){
            return;
        }
        Node start=head;
        while(start!=null){
            Node temp=meet;
            while(temp.next!=meet){
                if(temp.next==start){
                    temp.next=null;
                    return;
                }
                temp=temp.next;
            }
            start=start.next;
        }
    }

    public static void main(String[] args)throws Exception {
        cycle_removal cl=new cycle_removal();
        cl.addend(10);
        cl.addend(20);
        cl.addend(30);
        cl.addend(40);
        cl.addend(50);
        cl.addend(60);
        cl.addend(70);
        cl.addend(80);

        cl.removal();
        cl.display();
    }
}
