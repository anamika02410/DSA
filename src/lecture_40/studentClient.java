package lecture_40;

public class studentClient {
    public static void main(String[] args) {
        System.out.println("hey");
        student st=new student();
        st.name="harshit";
        st.age=20;
        st.introduce();
        student st1=new student();
        st1.name="anamika";
        st1.age=20;
        st1.sayhey("harshit");
    }
}
