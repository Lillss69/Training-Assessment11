package day4;
import java.util.Scanner;
public class constructor {
    String Name;
    constructor() {
        this("Evita");
        System.out.println("Default constructor gets called");
    }

    constructor(String Name) {
        //this(); //invoke default to parametrized
        this.Name = Name;
    }

    void display() {
        System.out.println(Name);
    }

    public static void main(String[] args) {
        constructor c1 = new constructor();
        c1.display();
    }
}
