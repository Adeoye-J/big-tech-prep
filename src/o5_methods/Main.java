package o5_methods;

public class Main {

    public static void main(String[] args){

        // Methods ===> A block of reusable code that is executed when called ()
        // Methods are unfamiliar with any variable declared in other methods -- use arguments instead

//        String name = "Jeremiah";
//
//        happyBirthday();
//        happyBirthday();
//        happyBirthday();
//
//        happyBirthdayWithName(name);

//        double result = square(3);
//        System.out.println(result);
//
//        String fullName = getFullName("jeremiah", "bankole");
//        System.out.println(fullName);

//        int age = 23;
//
//        if (ageCheck(age)){
//            System.out.println("You may sign up!");
//        } else {
//            System.out.println("You must be 18+ to sign up.");
//        }

    }

    static void happyBirthday(){
        System.out.println("Happy birthday to you!");
    }

    static void happyBirthdayWithName(String name){
        System.out.printf("Happy birthday to you %s", name);
    }

    static double square(double number){
        return number * number;
    }

    static String getFullName (String first, String last) {
        return first + " " + last;
    }

    static boolean ageCheck(int age){
//        if (age >= 18) {
//            return true;
//        } else {
//            return false;
//        }

        // Above could also be

        return age >= 18;
    }

}
