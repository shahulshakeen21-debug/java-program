import java.util.Scanner;

class PowerSeries {
    int x, n;

    // No-Argument Constructor
    PowerSeries() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter x: ");
        x = sc.nextInt();

        System.out.print("Enter n: ");
        n = sc.nextInt();

        int power = 1;

        System.out.println("Series:");

        for (int i = 1; i <= n; i++) {
            power = power * x;
            System.out.print(power + " ");
        }
    }

    public static void main(String[] args) {
        PowerSeries obj = new PowerSeries();
    }
}