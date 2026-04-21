import java.util.*;
public class ifelse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        //print the greeting
        System.out.print("Enter your choice out of (1,2,3):");
        int choice = sc.nextInt();
        if (choice==1){
            System.out.println("Hello");
        }else if (choice==2) {
            System.out.println("Namaste");
        }else if(choice==3){
            System.out.println("Bonjour");
        }else{
            System.out.println("Invalid number");
        }





            //practice
        // int age = sc.nextInt();
        // if(age>=18){
        //     System.out.println("Adult");
        // }
        // else{
        //     System.out.println("Not adult");
        // }
        // System.out.print("Enter your number:");
        // int a = sc.nextInt();
        // System.out.print("Enter your number:");
        // int b = sc.nextInt();
        // if(a==b){
        //     System.out.println("A is equal to B");
        // }else if((a<b)){
        //     System.out.println("A is greater than B");
        // }else{
        //     System.out.println("A is less than b");
        // }
        
        
        
        
        
        // if(number%2==0){
        //     System.out.println("Even");
        // }
        // else{
        //     System.out.println("Odd");
        // }
        
    }
}
