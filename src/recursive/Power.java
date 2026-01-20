package recursive;

public class Power {
    public static double power(double num, int pow){
        if (pow == 1){
            return num;
        }
        return num * power(num, pow-1);
    }

    public static void main(String[] args) {
        System.out.printf("5^3 is equal to: %f", power(5, 3));
    }
}
