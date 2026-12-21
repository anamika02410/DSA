package lecture_46;

public class LinkedList {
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
    private Node getnode(int k)throws Exception{
        if(k<0 || k>=size){
            throw new Exception("out of index");
        }
        Node temp=head;
        for(int i=0;i<k;i++){
            temp=temp.next;
        }
        return temp;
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
    public void addatindex(int item,int k)throws Exception{
        if(k==0){
            addfirst(item);
        }
       else if(k==size){
            addend(item);
        }
       else {
           Node kth=getnode(k-1);
           Node nn=new Node();
           nn.val=item;
           nn.next=kth.next;
           kth.next=nn;
        }
       size++;
    }
    public int getfirst() {
        return head.val;
    }
    public int getlast(){
        return tail.val;
    }
    public int getatindex(int k) throws Exception{
        return getnode(k).val;
    }
    public int removefirst(){
        Node temp=head;
        if(size==1){
            head=null;
            tail=null;
        }
        else{
            head=head.next;
            temp.next=null;
        }
        size--;
        return temp.val;
    }
    public int removelast() throws Exception{
        Node temp=tail;
        if(size==1){
            head=null;
            tail=null;
        }
        else{
            Node prev=getnode(size-2);
            tail=prev;
            tail.next=null;
        }
        size--;
        return temp.val;
    }
    public int removeatindex(int k) throws Exception{
        if(k==0){
            removefirst();
        }
        else if(k==size-1){
            removelast();
        }
        else{
            Node temp=getnode(k);
            Node prev=getnode(k-1);
           prev.next=temp.next;
            temp.next=null;
            size--;
            return temp.val;
        }
        return -1;
    }

    public void display(){
        Node temp=head;
        while(temp!=null){
            System.out.print(temp.val+"->");
            temp=temp.next;
        }
        System.out.println(".");
    }
}

