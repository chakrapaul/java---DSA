import java.util.Scanner;

public class arrays {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // int n = sc.nextInt();
        // int[] marks = new int[n];
        // for(int i=0;i<n;i++){
        //     marks[i] = sc.nextInt();
        // }
        // for(int i=0;i<n;i++){
        //     System.out.print(marks[i]+" ");
        // }


        
        //example
        // int n=sc.nextInt();
        // int[] u_input = new int[n];
        // for(int i=0;i<n;i++){
        //      u_input[i] = sc.nextInt();
        //  }

        //  int x = sc.nextInt();
        //  for(int i=0;i<u_input.length;i++){
        //     if(u_input[i]==x){
        //         System.out.println("Index of x is:"+i);
        //     }
        //  }


        //2d array
        int rows=sc.nextInt();int columns=sc.nextInt();
        int[][] matrix = new int[rows][columns];
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                matrix[i][j] = sc.nextInt();
            }
        }
        for(int i=0;i<rows;i++){
            for(int j=0;j<columns;j++){
                System.out.print(matrix[i][j]+" ");
            }
            System.out.println("");
        }
        

}
    
}
