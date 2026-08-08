import java.util.*;
public class pratice{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("enter the first number=");
        int a = sc.nextInt();
        System.out.print("enter the second number=");
        int b = sc.nextInt();
         int result = largestnumber(a, b);
         System.out.print("largest number="+result); 
    }
    public static int largestnumber(int num1,int num2){
        if(num1 > num2)
             {
            return num1;
        }
        else { 
        return num2;
       }
    }
}
    

