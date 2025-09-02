import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int a = in.nextInt();
        int b = in.nextInt();
        System.out.println(multiplyUsingAddition(a, b));
        System.out.println(multiplyUsingBits(a, b));
        System.out.println(multiplyUsingRecursion(a, b));
        System.out.println(multiply(a, b));
        System.out.println(multiplyLogExp(a, b));
        System.out.println(multiplyDivision(a, b));
    }
    static int multiplyUsingAddition(int a, int b) {
        int result = 0;
        boolean isNegative = false;
        if (a < 0) {
            a = -a;
            isNegative = !isNegative;
        }
        if (b < 0) {
            b = -b;
            isNegative = !isNegative;
        }
        for (int i = 0; i < b; i++) {
            result += a;
        }
        if (isNegative) {
            return -result;
        } else {
            return result;
        }
    }

    static int multiplyUsingBits(int a, int b) {
        int result = 0;
        boolean isNegative = false;
        if (a < 0) {
            a = -a;
            isNegative = !isNegative;
        }
        if (b < 0) {
            b = -b;
            isNegative = !isNegative;
        }
        while (b > 0) {
            if ((b & 1) != 0) {
                result += a;
            }
            a <<= 1;
            b >>= 1;
        }
        if (isNegative) {
            return -result;
        } else {
            return result;
        }
    }

    static int multiplyUsingRecursion(int a, int b) {
        if (b == 0) {
            return 0;
        }
        if (b > 0) {
            return a + multiplyUsingRecursion(a, b - 1);
        } else {
            return -multiplyUsingRecursion(a, -b);
        }
    }
    public static int multiply(int a, int b) {
        boolean isNegative = (a < 0) ^ (b < 0);
        a = Math.abs(a);
        b = Math.abs(b);
        int result = 0;

        while (b > 0) {
            if ((b & 1) == 1) result += a;
            a <<= 1;
            b >>= 1;
        }
        if (isNegative) {
            return -result;
        } else {
            return result;
        }
    }
    public static int multiplyLogExp(int a, int b) {
        if (a == 0 || b == 0) return 0;

        boolean isNegative = (a < 0) ^ (b < 0);
        double result = Math.exp(Math.log(Math.abs((double) a)) + Math.log(Math.abs((double) b)));

        if (isNegative) {
            return (int)-result;
        } else {
            return (int)result;
        }
    }
    public static int multiplyDivision(int a, int b) {
        if (a == 0 || b == 0) return 0;

        boolean isNegative = (a < 0) ^ (b < 0);
        double result = (double) Math.abs(a) / (1.0 / Math.abs(b));

        if (isNegative) {
            return (int)-result;
        } else {
            return (int)result;
        }
    }

}