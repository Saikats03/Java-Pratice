import java.util.Scanner;

public class SumOfDigits {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n= sc.nextInt();
        System.out.println(sum(n));

    }
    public static int sum(int n){
        int sum=0;
        int temp=n;
        while(temp!=0){
            sum+=temp%10;
            temp/=10;
        }
        return sum;
    }
}
