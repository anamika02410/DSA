package lecture_46;

public class LinkedList_client {
    public static void main(String[] args) throws Exception{
        LinkedList ll=new LinkedList();
        ll.addfirst(10);
        ll.addfirst(20);
        ll.addfirst(30);
        ll.addfirst(40);
        ll.display();
        ll.addend(-9);
        ll.display();
        ll.addatindex(98,2);
        ll.display();
        System.out.println(ll.getfirst());
        System.out.println(ll.getatindex(4));
        System.out.println(ll.removefirst());
        ll.display();
        System.out.println(ll.removelast());
        ll.display();
        System.out.println(ll.removeatindex(2));
        ll.display();


    }
}
