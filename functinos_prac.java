import static java.lang.Math.*;
import java.util.Scanner;

public class functinos_prac {
    
        //prob 1
        // public static int avgOfthreenum(int a,int b,int c){
        //     int avg = (a+b+c)/3;
        //     return  avg;
        // }

        //prob2
        // public static int sumOfallOdd(int a){
            
        //     return  (a*a);
        // }



        //prob3
        // public static int isGreater(int a, int b){
        //     if(a>b){return a;}
        //     else{
        //         return b;
        //     }
            
        // }


        //prob4
        // public static double circumOFcircle(int a){
        //     double result = 2*(PI*a);
        //     return  result;
        // }

        //prob5
        // public static void isEligible(int age){
        //     if(age>=18){
        //         System.out.println("This person is eligible to vote");
        //     }
        //     else{
        //         System.out.println("This person is not eligible to vote");
        //     }
        // }
    


        //prob8
        public static double  powerOfnum(int a,int b){
            return pow(a, b);
        }
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    // int n1 = sc.nextInt();int n2= sc.nextInt();int n3=sc.nextInt();
    // System.out.println("Average of three numbers:"+avgOfthreenum(n1, n2, n3));
        // int n = sc.nextInt();
        // System.out.println("Sum of all odd numbers from 1 to n:"+sumOfallOdd(n));
        // int n1, n2;
        // n1=sc.nextInt();n2=sc.nextInt();
        //  System.out.println("Greater of the given numbers:"+isGreater(n1,n2));
        // int r = sc.nextInt();
        // System.out.println("Circumfernce of the given circle:"+circumOFcircle(r));
        // int age = sc.nextInt();
        // isEligible(age);


        // prob 7
        // int count_of_zeros = 0;
        // int count_of_postive_numbers = 0;
        // int count_of_negative_numbers = 0;
        // int n = sc.nextInt();
        // int user_input;
        // for(int i=0;i<n;i++){
        //     user_input = sc.nextInt();
        //     if(user_input==0){
        //         count_of_zeros += 1;
        //     }
        //     else if(user_input>0){
        //         count_of_postive_numbers+=1;
        //     }
        //     else{
        //         count_of_negative_numbers+=1;
        //     }
        // }
        // System.out.println("Count of zeros:"+count_of_zeros);
        // System.out.println("Count of postive numbers:"+count_of_postive_numbers);
        // System.out.println("Count of negative numbers:"+count_of_negative_numbers);

        int x=sc.nextInt();int n=sc.nextInt();
        System.out.println("Value of number n raised by power x:"+powerOfnum(x,n));

    }
    
}
