import java.util.*;
public class practice{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("enter the number =");
        int a = sc.nextInt();
        int result = countdigit(a);
        System.out.print("number of digit"  + result);
    }
    public static int countdigit(int num){
        int count = 0; 
        while (num > 0){
        int lastdigit = num % 10;
         count ++;
        num = num / 10;
        }
          return count;
    }
}
    

