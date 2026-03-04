package day4;
class Apple{
    String brand="Apple";
    Apple(){
        System.out.println("Apple constructor called");
    }
    void showBrand(){
        System.out.println("Brand:"+brand);
    }

}
class iphone extends Apple{
    String Brand ="iphone 17";
    iphone(){
        super();
        System.out.println("iphone constructor called");
    }
    void display(){
        System.out.print("Model:"+brand);
        System.out.println("Company "+super.brand);
        super.showBrand();
    }
}
public class Super {
    public static void main(String[] args) {
        iphone obj = new iphone();
        obj.display();
    }
}
