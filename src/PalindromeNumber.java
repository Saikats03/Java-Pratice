import java.util.Scanner;

public class PalindromeNumber {
    public static int reverse(int n){
        int rev=0;
        while(n!=0){
            int digit=n%10;
            rev=rev*10+digit;
            n/=10;
        }
        return rev;
    }
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a number");
        int n=sc.nextInt();
        reverse(n);
        if(reverse(n)==n){
            System.out.println("The number"+" "+n+" "+"is a palindrome number");
        }
        else System.out.println("The number"+" "+n+" "+"is not a palindrome number");
    }
}
