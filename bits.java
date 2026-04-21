
import java.util.Scanner;

public class bits {
    
    public static void main(String[] args) {
        // int a = 5 ; int b = 6;
        // System.out.println(a|b);

        //bit mask , and operation 
        // get ith bit from n (GET Bit)
        Scanner sc = new Scanner(System.in);
        // System.out.print("Enter number n:");
        // int n  = sc.nextInt();
        // System.out.print("Enter pos number:");
        // int i = sc . nextInt();
        // int bit_mask = n<<i;(1<<i)
        // int result = n&bit_mask;
        // if(result!=0){
        //     System.out.println("Bit was one");;
        // }
        // else{
        //     System.out.println("Bit was zero");



        //bit mask , or operation 
        // set ith bit from n (SET Bit)
       
        // System.out.print("Enter number n:");
        // int n  = sc.nextInt();
        // System.out.print("Enter pos number:");
        // int i = sc . nextInt();
        // int bit_mask = 1<<i;
        // int result = n|bit_mask;
        // System.out.println(result);



        //bit mask , and with not operation 
        // clear ith bit from n (CLEAR Bit)
       
        // System.out.print("Enter number n:");
        // int n  = sc.nextInt();
        // System.out.print("Enter pos number:");
        // int i = sc . nextInt();
        // int bit_mask = 1<<i;
        // int op = ~bit_mask;
        // System.out.println(n&op);




        //bit mask , and with not operation for 0 and or operation for 1 
        // update ith bit from 1 to  n (UPDATE Bit)
       
        System.out.print("Enter number n:");
        int n  = sc.nextInt();
        System.out.print("Enter pos number:");
        int i = sc . nextInt();
        System.out.print("Enter oper number:");
        int oper = sc . nextInt();
        int bit_mask = 1<<i; int result;
        if(oper == 0){
            
            int op = ~bit_mask;
             result = op&n; 
             System.out.println(result);
        }
        else{
           
            result = n|bit_mask;
            System.out.println(result);
        }
        
        }


        }

    

