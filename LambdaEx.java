/*
@FunctionalInterface
interface A
{
    void show();
}


public class LambdaEx {

    public static void main(String[] args) {
        A obj = () -> System.out.println("in show");
        obj.show();
    }
}*/

@FunctionalInterface
interface A
{
    void show(int i);
}

public class LambdaEx {

    public static void main(String[] args) {
        A obj = i -> System.out.println("in show" + i);
        obj.show(5);
    }
}