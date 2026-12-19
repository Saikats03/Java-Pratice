import java.util.Scanner;

public class CountNoOfDigits {
    public static int count(int n){
        int count=0;
        if(n==0) return 1;
        else{
            int temp=n;
            while(temp!=0){
                temp/=10;
                count++;
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        System.out.println(count(n));
    }
}
