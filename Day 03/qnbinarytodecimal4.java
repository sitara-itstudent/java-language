public class qnbinarytodecimal4 {
  public static void bintodec(int binnum){
    int mynum = binnum;
    int dec = 0;
    int pow = 0;
    while(binnum > 0){
        int lastdigit = binnum % 10;
        dec = dec +(lastdigit) * (int) (Math.pow(2,pow));
        pow++;
          binnum = binnum /10 ;
    }
    System.out.println("decimal of" + mynum +" = "+ dec);
  }
  public static void main(String[] args) {
    bintodec(101);
  }  
}
