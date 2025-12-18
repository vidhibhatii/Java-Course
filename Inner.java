
class A {

    public void show() {
        System.out.println("in show");
    }

    public void run() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    static class B {

        public void config() {
            System.err.println("in config");
        }

    }

}

public class Inner {

    public static void main(String[] args) {
        A obj = new A();
        obj.show();

        A.B obj1 = new A.B();
        obj1.config();
    }
}
