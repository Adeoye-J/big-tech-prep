package o8_array;

import java.util.Arrays;
import java.util.Scanner;

public class Main {

    public static void main(String[] args){

        // array = a collection of values of the same data type
        //          * think of it as a variable that can store more than 1 value.*

//        String[] fruits = {"apple", "orange", "banana", "pineapple"}; // array with more than one value but with the same data type.

//        System.out.println(fruits);
        // The above gives the memory address
        // Arrays fall under the reference data type
        // Each value within an array is known as an element
        // To access an element, we have to indicate an index number

//        System.out.println(fruits[2]);
        // If you try accessing an element that doesn't exist, you get an exception error

        // You can change the value at a given index
//        fruits[0] = "coconut";
//        System.out.println(fruits[0]);

        // to get the length of an array
//        int numOfFruits = fruits.length;
//        System.out.println(numOfFruits);

        // to print all of the element of an array, we could use a for loop
//        for(int i = 0; i < fruits.length; i++){
//            System.out.println(fruits[i]);
//        }
        // Could also print each element and separate with a space
//        for(int i = 0; i < fruits.length; i++){
//            System.out.print(fruits[i] + " ");
//        }

        // Enhanced for loop
        // Also known as a for-each loop
//        for(String fruit : fruits){
//            System.out.println(fruit);
//        }

        // To sort an array - there's a built in sort method
        // You may need to import Array
//        Arrays.sort(fruits);
//
//        for(String fruit : fruits){
//            System.out.println(fruit);
//        }

        // To fill/replace every element within an array with a valie
//        Arrays.fill(fruits, "pineapple");
//
//        for(String fruit : fruits){
//            System.out.println(fruit);
//        }



        // Exercise
        // Entering user inputs/data into an array

        // Before assigning values into an array, the compiler needs to know the size of the array

//        String[] foods = {"pizza", "donut", "sausage", "rice"}; // This Array has 4 elements and are already filled with values

        // If you create an empty one, then you have an Array with no element
//        String[] items = {};

        // NO values can be assigned
//        items[0] = "order";

//        System.out.println(items.length);
        // returns an Array index out of bounds exception error

        // We want to be sure we set a size for the array even if it's empty before we can assign values
//        String[] foods = new String[4]; // An empty array that has space for 4 string values
//
//        foods[0] = "pizza";
//        foods[1] = "donut";
//        foods[2] = "sausage";
//        foods[3] = "rice";
//
//        for (String food: foods){
//            System.out.println(food);
//        }

//        Scanner scanner = new Scanner(System.in);

//        String[] foods = new String[4]; // An empty array that has space for 4 string values
        // Instead of setting a static size for the array, let the user choose the number of foods they want to enter.
//
//        String[] foods;
//        int size;
//
//        System.out.print("What number of food do you want? ");
//        size = scanner.nextInt();
//        scanner.nextLine();
//
//        foods = new String[size];
//
//        for(int i = 0; i < foods.length; i++){
//            System.out.print("Enter a food: ");
//            foods[i] = scanner.nextLine();
//        }
//
//        for (String food: foods){
//            System.out.println(food);
//        }
//
//        scanner.close();



        // Exercise
        // Search through the elements of an array and return the index of a target

        // Integers Sample
//        int[] numbers = {1, 6, 7, 4, 9, 2, 5};
//        int target = 5;
//        boolean isFound = false;
//
//        // Using a for loop to iterate the elements to see if the target exists in the numbers array
//        for (int i = 0; i < numbers.length; i++){
//            if (target == numbers[i]){ // If the contents of the array were strings, this won't work because strings are reference data types.
//                System.out.println("Element found at index: " + i);
//                isFound = true;
//                break;
//            }
//        }
//
//        if (!isFound){
//            System.out.println("Element not found in the array!");
//        }

        // String Sample
        // Accept user input for target

//        Scanner scanner = new Scanner(System.in);
//
//        String[] fruits = {"apple", "banana", "pawpaw", "orange"};
//        boolean isFound = false;
//        String target;
//
//        System.out.print("Enter a fruit to search for: ");
//        target = scanner.nextLine();
//
//        // Using a for loop to iterate the elements to see if the target exists in the numbers array
//        for (int i = 0; i < fruits.length; i++){
//            if (fruits[i].equals(target)){ // This comparison approach checks the actual value as opposed to "==" which compares the references of the string location
//                System.out.println("Element found at index: " + i);
//                isFound = true;
//                break;
//            }
//        }
//
//        if (!isFound){
//            System.out.println("Element not found in the array!");
//        }
//
//        scanner.close();


        // varargs = allow a method to accept a varying number of arguments
        //           makes methods more flexible, no need for overloaded methods
        //           java will pack the arguments into an array
        //           ... (ellipsis)



//        System.out.println(add(1, 2, 3, 4, 5));
//        System.out.println(add(1, 2, 3, 4, 5, 6, 7, 8));
//
//        System.out.println(average(1, 2, 3, 4, 5));
//        System.out.println(average());



        // 2D Array = An array where each element is an array
        //
        //          Useful for storing a matrix of data


//        String[] fruits = {"apple", "orange", "banana"};
//        String[] vegetables = {"potato", "onion", "carrot"};
//        String[] meats = {"chicken", "pork", "beef", "fish"};
//
//        String[][] groceries  = {fruits, vegetables, meats};

        // same as

//        String[][] groceries  = {{"apple", "orange", "banana"},
//                                {"potato", "onion", "carrot"},
//                                {"chicken", "pork", "beef", "fish"}};
//
//        groceries[1][2] = "celery"; // Modification
//        groceries[2][1] = "eggs"; // [row][column]
//
//
//        for (String[] foods : groceries){
//            System.out.println(foods); // Will give us memory addresses
//            for (String food: foods){
//                System.out.print(food + " ");
//            }
//            System.out.println(); // A line to move the next array to a new line
//        }


        // Exercise

//        char[][] telephone = {{'1', '2', '3'},
//                              {'4', '5', '6'},
//                              {'7', '8', '9'},
//                              {'*', '0', '#'}};
//
//        for (char[] row: telephone){
//            for (char number: row){
//                System.out.print(number + " ");
//            }
//            System.out.println();
//        }

    }


//    static int add(int... numbers){ // The argument gets packed into an array
//        int sum = 0;
//
//        for(int number: numbers){
//            sum += number;
//        }
//
//        return sum;
//    }

//    static double average(double... numbers){
//        double sum = 0;
//
//        if(numbers.length == 0){
//            return 0;
//        }
//
//        for(double number: numbers){
//            sum += number;
//        }
//
//        return sum / numbers.length;
//    }


}
