public class selection_sort {

    public static void printArray(int arr[]){
        for(int i:arr){
            System.out.print(i+" ");
        }
    }
    public static void main(String[] args) {
        int arr[] = {7,3,8,1,2};

        //selection sort
        int smallest;
        for(int i=0;i<arr.length;i++){
            smallest = i;
            for( int j=i+1;j<arr.length;j++){
                if(arr[j]<arr[smallest]){
                    smallest = j;
                }
            }

            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;
        }
        printArray(arr);
    }
    
}
