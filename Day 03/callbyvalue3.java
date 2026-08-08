public class callbyvalue3{ 
    public static void change (int num){
         num = 10;
    }
public static void main(String[] args) {
    int a = 5;
    change(a);
    System.out.print(a);
}
    
}

        
    

