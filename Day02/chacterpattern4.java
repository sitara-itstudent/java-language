public class chacterpattern4 {
    public static void main(String[] args) {
        int n = 4;
        char ch ='A';
        for(int line = 1; line<=4; line++){
            for(int j = 1; j <= line; j++){
                System.out.print(ch);
                ch++;
            }
            System.out.println();
        }
    }
}
