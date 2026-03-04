package day5;
abstract class Shape{
    abstract void draw();
    void area(){
        System.out.println("Area of a shape");
    }
}
class Circle extends Shape{
    @Override
    void draw(){
        System.out.println("Drawing a circle");
    }
}
public class Abstractiondemo {
    public static void main(String[] args){
        Shape s=new Circle();
        s.draw();
        s.area();
    }
}
