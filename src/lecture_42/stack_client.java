package lecture_42;

public class stack_client {
    public static void main(String[] args) throws Exception{
        stack_implement st=new stack_implement();
        st.push(30);
        st.push(90);
        st.push(80);

        System.out.println(st.pop());
        System.out.println(st.peek());
        System.out.println(st.size());
       st.display();
    }
}
