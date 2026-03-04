package day5;
abstract class Appliance{
    abstract void turnOn();
    void plugIn(){
        System.out.println("Appliance in plug");
    }
}
class Fan extends Appliance{
    @Override
    void turnOn(){
        System.out.println("Fan is spinning");
    }
}
public class abstractiondemo1{
    public static void main(String[] args) {
        Appliance a=new Fan();
        a.plugIn();
        a.turnOn();
    }
}
