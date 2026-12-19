public class SwapTwoNumbers {
    public static void swap(int a, int b){
        int temp;
        temp=a;
        a=b;
        b=temp;
        System.out.println("A="+" "+a+" B="+" "+b);
    }
    public static void swapWithoutThirdVariable(int a,int b){
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("A="+" "+a+" B="+" "+b);
    }
    public static void swapWithoutThirdVariableXOROperator(int a,int b){
        a=a^b;
        b=a^b;
        a=a^b;
        System.out.println("A="+" "+a+" B="+" "+b);
    }
    public static void main(String[] args) {
        int a=5;
        int b=3;
        swap(a,b);
        swapWithoutThirdVariable(a,b);
        swapWithoutThirdVariableXOROperator(a,b);
    }
}
