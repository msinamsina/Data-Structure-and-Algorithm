package recursive;

public class Factorial {
    public static int factorial(int n){
        if (n==0 || n==1){
            return 1;
        }
        return n * factorial(n-1);
    }

    public static void main(String[] args) {
        System.out.printf("Factorial 5 is equal to: %d", factorial(5));
        System.out.printf("Factorial 6 is equal to: %d", factorial(6));
        System.out.printf("Factorial 7 is equal to: %d", factorial(7));
    }
}
