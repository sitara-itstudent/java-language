import java.util.*;
public class evenqn2 {
    public static boolean iseven (int a){
        if(a % 2 ==0){
            return true;
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("enter the number:");
        int num = sc.nextInt();
        
         if (  iseven(num)){
            System.out.println("number is even");
         }
         else
            System.out.println("number is odd");
    }


    
}
    

