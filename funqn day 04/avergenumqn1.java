import java.util.*;
public class avergenumqn1 {
    public  static int avgnumber(int num1, int num2,int num3){

        int average = (num1 +num2 + num3)/3;
        return average;

    }
public static void main(String[] args) {
    Scanner sc = new  Scanner (System.in);
    System.out.println( "enter the 1st number");
    int a = sc.nextInt();

    System.out.println( "enter the 2nd number");
    int b = sc.nextInt();

     System.out.println( "enter the 3rd number");
    int c = sc.nextInt();

    int average =avgnumber(a,b,c);

    System.out.println("average of the number "+average);

}
    
}