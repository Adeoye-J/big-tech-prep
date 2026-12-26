package o16_static;

public class Main {

    public static void main(String[] args){

        // static = Makes a variable or method belong to the class
        //          rather than to any specific object.
        //          commonly used for utility methods or shared resources.

        Friend friend1 = new Friend("David");
        Friend friend2 = new Friend("Peter");
        Friend friend3 = new Friend("James");
        Friend friend4 = new Friend("Philemon");
        Friend friend5 = new Friend("Balor");

//        System.out.println(friend1.numOfFriends);
//        System.out.println(friend2.numOfFriends);
//        System.out.println(friend3.numOfFriends);

        // When calling a static variable, it's best accessed via the class and not via an object, since it'll always give the same result for any object instance. Calling it from a class is more appropriate.
        System.out.println(Friend.numOfFriends); // Also makes it clear that you're accessing a static attribute.

        Friend.showFriends(); // Since showFriends is static, we also access it via the class and not via an instance of it.



        // Another place we see the static method being used is through the Math class.

        // Math is a utility method, we don't have to go call "Math math1 = new Math();" and then accessing it like ... math1.round(3.99).
        // That would be very silly.

//        Math.round(3.99); // We access it through the class name and don't need to create any Math object.

    }

}
