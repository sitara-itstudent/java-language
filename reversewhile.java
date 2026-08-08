 import java.util.*;
 public class reversewhile{
   public static void main (String[]args){ 
       int n;
       System.out.print("enter the number:");
       Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        while(n>0){
             int lastdigit = n % 10;
             System.out.print(lastdigit);
             n = n/10;
        }
      
        
    
   }
 }