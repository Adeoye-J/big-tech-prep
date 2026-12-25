package o12_oop;

public class Car {

    // They can hold data
    // These are known as attributes --- in this case, things a car has.
    String make = "Ford";
    String model = "Mustang";
    int year = 2025;
    double price = 49999.99;
    boolean isRunning = false;

    // They can also perform actions (having their methods)
    void start(){
        isRunning = true;
        System.out.println("You started the engine");
    }

    void stop(){
        isRunning = false;
        System.out.println("You stopped the engine");
    }

    void drive(){
        System.out.println("You drive the " + model);
    }

    void brake(){
        System.out.println("You brake the " + model);
    }

}
