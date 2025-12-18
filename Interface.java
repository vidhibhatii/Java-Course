
// claass - interafce -> implements
// interface-interface-> extends
/*
interface A {

    int age=44; //final and static by default
    String area="Mumbai";
    void show();

    void config();
}

interface X {

    void run();
}

interface Y extends X {

}

class B implements A, Y {

    @Override
    public void show() {
        System.out.println("in a show");
    }

    @Override
    public void config() {
        System.out.println("in a config");
    }

    @Override
    public void run() {
        System.out.println("running");
    }
}

public class Interface {

    public static void main(String[] args) {
        A obj;
        obj = new B();
        obj.show();
        obj.config();
        obj.run();

        //System.out.println("A.area");
    }
}
*/

//functional interface

@FunctionalInterface
interface A{
    void show();
}
//class B implements A{
//    public void show()
//    {
//        System.err.println("in show");
//    }
//}

public class Interface{
    public static void main(String[] args) {
        A obj = () -> {
            System.out.println("in show");
        };
        obj.show();
    }
}