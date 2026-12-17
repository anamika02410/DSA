package lecture_42;

public class queue {
    private int[]arr;
    private int front=0;
    private int size=0;
    public queue(){
        arr=new int[5];
    }
    public queue(int n){
        arr=new int[n];
    }
    public boolean isEmpty(){
        return size==0;
    }
    public boolean isFull() {
        return size == arr.length;
    }
    public void enqueue(int item) throws Exception{
        if(isFull()){
            throw new Exception("queue is full");
        }
        int idx=front+size;
arr[idx]=item;
size++;
    }
    public int dequeue(){
        int rv=arr[front];
        front=(front+1)%arr.length;
        size--;
        return rv;
    }
    public int getfront() throws Exception{
        if(isEmpty()){
            throw new Exception("stack is empty");
        }
        int rv=arr[front];
        return rv;
    }
    public void display(){
        for(int i=0;i<size;i++){
            int idx=(front+i)%arr.length;
            System.out.println(arr[idx]);
        }
    }
}
