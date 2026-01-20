package recursive;

public class Fibonacci {
    public static int fibo(int n) {
        if (n==1 || n==0){
            return n;
        }else{
            return fibo(n-1) + fibo(n-2);
        }
    }

    public static void main(String[] args) {
        System.out.printf("Fibonacci 5 is: %d\n", fibo(5));
        System.out.printf("Fibonacci 6 is: %d\n", fibo(6));
        System.out.printf("Fibonacci 7 is: %d\n", fibo(7));
    }
}
