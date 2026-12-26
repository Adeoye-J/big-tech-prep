package o15_array_of_objects;

public class Main {

    public static void main(String[] args){

//        Car car1 = new Car("Mustang", "Red");
//        Car car2 = new Car("Corvette", "Blue");
//        Car car3 = new Car("Charger", "Yellow");

//        Car[] cars = new Car[3];
//        Car[] cars = {car1, car2, car3};

//        for (int i = 0; i < cars.length; i++){
//            cars[i].drive();
//        }

        // Same as
//        for(Car car: cars){
//            car.drive();
//        }

        // cars could be created this way without instantiating three different unique identifier - these are known as anonymous objects
        Car[] cars = {new Car("Mustang", "Red"), new Car("Corvette", "Blue"), new Car("Charger", "Yellow")};


        // Changes all the colors of the cars
        for(Car car: cars){
            car.color = "black";
        }

        for(Car car: cars){
            car.drive();
        }
    }

}
