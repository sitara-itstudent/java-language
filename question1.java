import java.util.*;
public class question1 {
public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int evensum = 0;
    int oddsum = 0;
    System.out.print("enter the how many number:");
    int n = sc.nextInt();

    for(int i = 1; i<=n; i++){
        System.out.println("enter the number :");
        int num = sc.nextInt();
        if(num % 2 == 0){
            evensum = evensum + num;
        }
        else{
            oddsum = oddsum +num;
        }
    }
    System.out.print("sum of the even number:" + evensum);
    System.out.print("sum of the odd number:" + oddsum);

    
}
    
}