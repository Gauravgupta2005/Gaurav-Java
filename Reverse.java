public class Reverse {
    public static void main(String[] args) {
        
        int n = 63832;
         while (n > 0){
           int  Lastdigit = n%10;

           System.out.print(Lastdigit+" ");

           n = n/10;
           


         }
         System.out.println();
    }
}