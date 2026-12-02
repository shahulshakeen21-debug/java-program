class Vehicle {

    static {
        System.out.println("1. Vehicle static block");
    }

    {
        System.out.println("4. Vehicle instance block");
    }

    Vehicle(String name) {
        System.out.println("5. Vehicle constructor");
        describe();
    }

    void describe() {
        System.out.println("Vehicle describe()");
    }
}

class Car extends Vehicle {

    static {
        System.out.println("2. Car static block");
    }

    int wheels = 4;

    {
        System.out.println("6. Car instance block");
    }

    Car() {
        this(4);
        System.out.println("8. Car no-arg constructor");
    }

    Car(int wheels) {
        super("Generic");
        this.wheels = wheels;
        System.out.println("7. Car(int) constructor");
    }

    @Override
    void describe() {
        System.out.println(
                "Car describe(): wheels = " + wheels);
    }
}

public class InitializationTracer {

    public static void main(String[] args) {

        System.out.println("First object:");
        new Car();

        System.out.println("\nSecond object:");
        new Car();
    }
}