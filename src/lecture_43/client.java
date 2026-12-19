package lecture_43;

public class client {
    public static void main(String[] args) {
        p obj=new p();
        System.out.println(obj.d);
        System.out.println(obj.d1);
        obj.fun();
        obj.fun1();

        c obj1=new c();
        System.out.println(obj1.d);
        System.out.println(obj1.d2);
        obj1.fun();
        obj1.fun1();
        System.out.println(obj.d);

        p obj2=new c();
        System.out.println(obj2.d);
        System.out.println(obj2.d1);
        System.out.println(((c)obj2).d2);
        obj2.fun();

    }
}
