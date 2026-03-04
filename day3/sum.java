public class sum { //blueprint or template
    int add(int a,int b)
    {
        int add=a+b;
        return add;
    }
    public static void main(String[] args) {
        sum ob=new sum();
        System.err.println(ob.add(5,6));
        System.err.println(ob.add(10,6));
    }
}