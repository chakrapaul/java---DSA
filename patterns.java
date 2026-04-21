public class patterns {
    public static void main(String[] args) {
        //pattern 1
        // for(int i=1;i<=4;i++){
        //     // System.out.println("*");
        //     for(int j=1;j<=5;j++){
        //         System.out.print("*");
        //         }
        //         System.out.println("");
        // }

        //pattern2 hollow rectangle
        // int i,j; int n = 4; int m = 5;
        // for(i=1;i<=n;i++){
        //     for(j=1;j<=m;j++){
        //         if(i==1 || j==1 || i==n || j==m){
        //             System.out.print("*");
        //         }
        //         else{
        //             System.out.print(" ");
        //         }
        //     }
        //     System.out.println("");
        // }


        //pattern 3
        // int i,j;
        // for(i=1;i<=4;i++){
        //     for(j=1;j<=i;j++){
        //         System.out.print("*");
        //     }
        //     System.out.println("");
        // }



        //pattern4 
        // for (int i=1;i<=4;i++){
        //     for(int j=4;j>=i;j--){
        //         System.out.print("*");
        //     }
        //     System.out.println("");
        // }


        //pattern5
        // int n = 4;int m=4;
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n-i;j++){
        //         System.out.print(" ");
        //     }
        //     for(int k=1;k<=i;k++){
        //         System.out.print("*");
        //     }
        //     System.out.println("");
        // }



        //pattern6
        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println("");
        // }

        //pattern7
        // for(int i=5;i>=1;i--){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println("");
        // }


        //pattern8
        // int num=1;
        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=i;j++){
        //         System.out.print(num+" ");
        //         num++;
        //     }
        //     System.out.println("");
        // }



        //pattern9
        // for(int i=1;i<=5;i++){
        //     for(int j=1;j<=i;j++){
        //         int sum = i + j;
        //         if (sum%2==0) {
        //            System.out.print("1 "); 
        //         }
        //         else{
        //             System.out.print("0 ");
        //         }
        //     }
        //     System.out.println("");
        // }




        //pattern10 - butterfly pattern
        // 
        


        //pattern11 - sloid rhombus
        // int n = 5;
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=(n-i);j++){
        //         System.out.print(" ");
        //     }
        //     for(int k=1;k<=n;k++){
        //         System.out.print("*");
        //     }
        //     System.out.println("");
        // }


        //pattern12 number pyramid
        // int n=5;
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=(n-i);j++){
        //          System.out.print(" ");
        //      }
        //     for(int j=1;j<=i;j++){
        //         System.out.print(i+" ");
        //     }
        //     System.out.println("");
        // }




        //pattern 13 - palindromic pyramid
        // int n =5;
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=n-i;j++){
        //         System.out.print(" ");
        //     }
        //     for(int k=i;k>=1;k--){
        //         System.out.print(k);
        //     }
        //     for(int k =2 ; k<=i;k++){
        //         System.out.print(k);
        //     }
        //     System.out.println("");
        // }



        //pattern14
        int n=4;
        //upper half
        for(int i=1;i<=n;i++){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println("");
        }
        //lower half
        for(int i=n;i>=1;i--){
            for(int j=1;j<=n-i;j++){
                System.out.print(" ");
            }
            for(int j=1;j<=i;j++){
                System.out.print("* ");
            }
            System.out.println("");
        }
    } 
}
