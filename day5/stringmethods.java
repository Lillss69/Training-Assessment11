package day5;
import java.util.Scanner;
public class stringmethods {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a string");
        String str=sc.nextLine();
        System.out.println("Length: "+str.length());
        System.out.println("Uppercase: "+str.toUpperCase());
        System.out.println("LowerCase: "+str.toLowerCase());
        System.out.println("Character at index: "+str.charAt(2));
        System.out.println("Substring: "+str.substring(0,4));
        String str1="Alien Force";
        System.out.println("Concat: "+str.concat(str1));
        System.out.println("Using: "+str+str1);
        System.out.println("Equals: "+str.equals("Ben 10"));
        System.out.println(str.equalsIgnoreCase("ben10"));
        System.out.println(str.replace("10","Ten"));
        String speed=" "+str+" ";
        System.out.println(speed.trim());
        System.out.println(str.startsWith("B"));
        System.out.println(str.indexOf('e'));
        System.out.println(str.compareTo("Ben 10"));
        String[] words=str.split(" ,");
        for(String word: words){
            System.out.println(word);
        }
        for (int i = 0; i < str.length(); i++) {
            char c=str.charAt(i);
            if(Character.isLetter(c)){
                System.out.println(c+" is a letter");
            }
            else if(Character.isDigit(c))
            {
                System.out.println(c+" is a digit");
            }
            else{
                System.out.println("is neither a digit nor a number");
            }

        }

    }

}