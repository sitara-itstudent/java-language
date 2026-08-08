import java.util.*;
public class suminteger{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.print("enter the integer value =");
        int a = sc.nextInt();
        int result = countinteger(a);
        System.out.print("sum of digit = " +result);
    }
    public static int countinteger(int num){
        int sum = 0;
        while(num >0 ){
            int lastdigit= num % 10;
            sum = sum +lastdigit;
            num = num /10;
        }
        return sum;
    }
}

