import java.util.Arrays;
import java.util.Scanner;

public class SecondLargestElement {
    public static int secondLargest(int[] arr){
        int max=Integer.MIN_VALUE;
        int secMax=Integer.MIN_VALUE;

        if(arr==null || arr.length<2) return 0;

        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                secMax=max;
                max=arr[i];
            }
            else if(arr[i] < max && arr[i] > secMax) {
                secMax = arr[i];
            }
        }
        return secMax;
    }
    static int getSecondLargestSort(int[] arr) {
        int n = arr.length;

        // Sort the array in non-decreasing order
        Arrays.sort(arr);

        // start from second last element as last element is the largest
        for (int i = n - 2; i >= 0; i--) {

            // return the first element which is not equal to the
            // largest element
            if (arr[i] != arr[n - 1]) {
                return arr[i];
            }
        }

        // If no second largest element was found, return -1
        return -1;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the no. of elements:");
        int noOfElements = sc.nextInt();
        int[] arr =new int[noOfElements];
        System.out.println("Enter elements");
        for(int i=0;i< arr.length;i++){
            arr[i]=sc.nextInt();
        }
        System.out.println(secondLargest(arr));
    }
}
