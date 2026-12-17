package lecture_42;

import java.util.Stack;

public class insert_button_in_stack {
    public static void main(String[] args) {
        Stack<Integer> st = new Stack<>();
        st.push(10);
        st.push(20);
        st.push(30);
        st.push(40);
        insert(st,-9);
        System.out.println(st);
        System.out.println(st.pop());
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