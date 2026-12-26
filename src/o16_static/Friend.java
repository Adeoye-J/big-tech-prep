package o16_static;

//public class Friend {

//    int numOfFriends;
//    String name;

//    Friend(String name){
//        this.name = name;
//        numOfFriends++; // Whenever a Friend object is created, we increment the numOfFriends.
//        // Doesn't work though, they each have the same copy of the initiated variables, and hence ends up being one(1) for every object instance created
//        // The only way it works is if the numOfFriends variable is initiated with static if we want to be able to keep track of the numOfFriends for each object instance created
//    }

//}

public class Friend {

    static int numOfFriends; // The Friend class owns this and all objects have access to it.
    String name;

    Friend(String name){
        this.name = name;
        numOfFriends++;
    }

    static void showFriends(){
        System.out.println("You have " + numOfFriends + " total friends."); // since it's static, you don't need "this." to reference numOfFriends
    }

}