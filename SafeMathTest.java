class SafeMath {

    static long add(int a, int b) {
        long result = (long) a + b;

        if (result > Integer.MAX_VALUE ||
                result < Integer.MIN_VALUE) {
            throw new ArithmeticException(
                    "Integer addition overflow: " + a + " + " + b);
        }

        return result;
    }

    static long multiply(int a, int b) {
        long result = (long) a * b;

        if (result > Integer.MAX_VALUE ||
                result < Integer.MIN_VALUE) {
            throw new ArithmeticException(
                    "Integer multiplication overflow: " + a + " * " + b);
        }

        return result;
    }

    static byte toByte(int value) {
        if (value < Byte.MIN_VALUE || value > Byte.MAX_VALUE) {
            throw new ArithmeticException(
                    "Byte truncation: " + value);
        }

        return (byte) value;
    }
}

public class SafeMathTest {
    public static void main(String[] args) {

        try {
            System.out.println(
                    SafeMath.add(Integer.MAX_VALUE, 1));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println(
                    SafeMath.multiply(100000, 100000));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }

        try {
            System.out.println(
                    SafeMath.toByte(200));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}