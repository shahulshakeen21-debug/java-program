import java.util.Scanner;

class Series {
    Series(int x, int n) {
        double sum = 1;

        System.out.print("Series: 1 ");

        for (int i = 1; i <= n; i++) {
            double term = 1.0 / Math.pow(x, i);
            System.out.print("+ " + term + " ");
            sum += term;
        }

        System.out.println("\nSum = " + sum);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        int x = sc.nextInt();

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        Series obj = new Series(x, n);
    }
}