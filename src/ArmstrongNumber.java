import java.util.Scanner;

public class ArmstrongNumber {
    public static int count(int n){
        int count=0;
        if(n==0) return 1;
        else {
            int temp=n;
            while(temp!=0){
                temp/=10;
                count++;
            }
        }
        return count;
    }
    public static boolean checkArmstrong(int n){
        int originalNum,remainder;
        int result=0;
        int digits=count(n);
        originalNum=n;
        while(originalNum!=0){
            remainder=originalNum%10;
            result+=Math.pow(remainder,digits);
            originalNum/=10;
        }
        if(result==n) return true;
        else return false;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the number");
        int n=sc.nextInt();
        System.out.println(checkArmstrong(n));
    }
}
