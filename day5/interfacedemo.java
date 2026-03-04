package day5;
interface Animal{
    void sound();
    default void bite(){
        System.out.println("Animal bite");
    }

}
class cat implements Animal{
    @Override
    public void sound(){
        System.out.println("Meow Meow");
    }
}
public class interfacedemo {
    public static void main(String[] args) {
        Animal c=new cat();
        c.sound();
        c.bite();

    }

}