
abstract class Car {

    public abstract void drive();

    public abstract void fly();

    public void playMusic() {
        System.out.println("play music");
    }

}

abstract class WagonR extends Car {

    @Override
    public void drive() {
        System.out.println("Driving...");
    }
}

class updatedWagonR extends WagonR//concrete class
{

    @Override
    public void fly() {
        System.out.println("flyingggggg");
    }

}

public class Demo {

    public static void main(String[] args) {
        Car obj = new updatedWagonR();
        obj.drive();
        obj.playMusic();
        obj.fly();

    }
}
