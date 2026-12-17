package lecture_42;

import java.util.Stack;

public class reverse_stack {
    public static void main(String[] args) {
        Stack<Integer>st=new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        st.push(50);
        System.out.println(st);
        reverse(st);
        System.out.println(st);
    }
    public static void reverse(Stack<Integer>st){
        if(st.isEmpty()){

            return;
        }
        int i=st.pop();
        reverse(st);
     insert(st,i);
    }
    public static void insert(Stack<Integer> st,int item){
        if(st.isEmpty()){
            st.push(item);
            return;
        }
        int i=st.pop();
        insert(st,item);
        st.push(i);
    }
}
