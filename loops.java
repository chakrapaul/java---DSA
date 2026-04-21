
import java.util.Scanner;

public class loops {
    public static void main(String[] args) {

            // number table
            Scanner sc = new Scanner(System.in);
            int n= sc.nextInt();
            for (int i=0;i<11;i++) {
                System.out.println(n+"x"+i+"="+(n*i));
            }



        //sum of n
        // Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int sum = 0;
        // for (int i=1;i<=n;i++) {
        //     sum = sum + i;
        // }
        // System.out.println("Sum of n natural numbers:"+sum);


        // for(int i=0;i<11;i++){
        //     // System.err.println("YO!1");
        //     System.out.println(i);
        //}

        //while
        // int i=0;
        // while(i<11){
        //     System.out.println(i);
        //     i = i+1;
        // }

        //do while
        // int i =0;
        // do{
        //     System.out.println(i);
        //     i=i+1;
        // }while(i<11);
    }
}
