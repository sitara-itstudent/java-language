import java.util.*;
public class pratice2{
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int a = sc.nextInt();
        String result = predictage(a);
         System.out.print(result);
        
    }
    public static String predictage(int num){
        if( num >= 18){
          return"eligible for vote";

        }
        else{
            return"not eligible for vote";
        }
    }

}
    

