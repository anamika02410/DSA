package lecture_42;

public class stack_implement {
    private int[]arr;
    private int top=-1;
    public stack_implement(){
        arr=new int[5];
    }
    public boolean isEmpty(){
        return top==-1;
    }
    public boolean isFull(){
return (top==arr.length-1);
    }
    public void push(int item) throws Exception {
        if (isFull()) {
            throw new Exception("stack is full");
        }
        top++;
        arr[top]=item;
    }
    public int pop() throws Exception{
        if(isEmpty()){
            throw new Exception("stack is empty");
        }

        int item=arr[top];
        top--;
        return item;
    }
    public int peek() throws Exception{
        if(isEmpty()){
            throw new Exception("stack is empty");
        }
        int item=arr[top];
        return item;
    }
    public int size() {
        return top + 1;
    }
    public void display(){
        for(int i=0;i<=top;i++){
            System.out.print(arr[i]+" ");
        }
        System.out.println();
    }

}
