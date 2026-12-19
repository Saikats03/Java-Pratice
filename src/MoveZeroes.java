import java.util.Arrays;

public class MoveZeroes {
    public static void moveZeroes(int[] arr){
        int n=arr.length;
        int[] temp=new int[n];

        int j=0;
        for(int i=0;i<n;i++){
            if(arr[i]!=0){
                temp[j++]=arr[i];
            }
        }
        while(j<n){
            temp[j++]=0;
        }
        for(int i=0;i<n;i++){
            arr[i]=temp[i];
        }
    }
    static void pushZerosToEnd(int[] arr)
    {

        int count = 0;

        // If the element is non-zero, replace the element
        // at index 'count' with this element and increment
        // count
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0)
                arr[count++] = arr[i];
        }

        // Now all non-zero elements have been shifted to
        // the front. Make all elements 0 from count to end.
        while (count < arr.length)
            arr[count++] = 0;
    }

    static void pushZerosToEndSwap(int[] arr)
    {

        int count = 0;

        // If the element is non-zero, replace the element
        // at index 'count' with this element and increment
        // count
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 0)
                arr[count++] = arr[i];
        }

        // Now all non-zero elements have been shifted to
        // the front. Make all elements 0 from count to end.
        while (count < arr.length)
            arr[count++] = 0;
    }

    public static void main(String[] args) {
        int[] arr={1,0,2,0,0,3,5};
        moveZeroes(arr);
        for(int num:arr){
            System.out.print(num+" ");
        }
    }
}
