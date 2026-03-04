package day3;
import java.util.Scanner;
public class Avengers {
    String Name;
    Avengers(String n){
        Name=n;
    }
    void display()
    {
        System.out.println(Name);
    }
    public static void main(String[] args) {
        Avengers a1=new Avengers("Iron Man");
        a1.display();
    }
}

