package day5;
public class string {
    public static void main(String[] args) {
        String st1="Rocky";
        String st2="Rocky";
        String st3="Adheera";
        System.out.println(st1.equals(st2));
        System.out.println(st1.equals(st3));
        System.out.println(st1.compareTo(st2));
        System.out.println(st2.compareTo(st3));
        System.out.println(st3.compareTo(st1));
    }
}
