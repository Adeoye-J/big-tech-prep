package o17_inheritance;

public class Main {

    public static void main(String[] args){

        // inheritance = One class inherits the attributes and methods from another class.
        //               Child <- Parent <- Grandparent

        Dog dog = new Dog();
        Cat cat = new Cat();

//        System.out.println(dog.isAlive);
//        System.out.println(cat.isAlive);
//
//        dog.eat();
//        cat.eat();

//        System.out.println(dog.lives);
//        System.out.println(cat.lives);

//        dog.speak();
//        cat.speak();

//        System.out.println(dog.isAlive);
//        System.out.println(cat.isAlive);

        Plant plant = new Plant();

        System.out.println(plant.isAlive);

        plant.photosynthesize();


//        Dog and Cat inherits from Animal; Animal inherits from Organism; Plant inherits from Organism. Animals and Plants aren't related.

//        dog.photosynthesize(); // Doesn't exist
    }

}
