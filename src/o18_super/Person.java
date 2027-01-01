package o18_super;

public class Person {

    // This will be the parent class - the super class

    String first;
    String last;

    Person(String first, String last){
        this.first = first;
        this.last = last;
    }

    void showName(){
        System.out.println(this.first + " " + this.last);
    }

}
