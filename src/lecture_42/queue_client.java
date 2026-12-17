package lecture_42;

public class queue_client {
    public static void main(String[] args) throws Exception{
        queue q=new queue();
        q.enqueue(60);
        q.enqueue(80);
        q.display();
        System.out.println(q.dequeue());
    }
}
