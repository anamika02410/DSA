package lecture_42;

public class reverse_queue {
    public static void main(String[] args) throws Exception {
        queue q=new queue();
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.display();
        reverse(q);
        q.display();

    }
    public static void reverse(queue q)throws Exception{
        if(q.isEmpty()){
            return;
        }
        int item=q.dequeue();
        reverse(q);
        q.enqueue(item);
    }
}
