import java.util.*;
public class pratice3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("enter the number");
        int a = sc.nextInt();
        printeven(a); 
    }
    public static void printeven(int num){
        for(int i=1; i<=num;i++){
            if(num % 2==0){
               System.out.println(i);
            }
            
        
            
        }
    }

    
}
    

