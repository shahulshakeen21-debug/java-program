
import java.util.Scanner;

public class SpiralRotation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int n, m;

        System.out.print("Enter rows: ");
        n = sc.nextInt();

        System.out.print("Enter columns: ");
        m = sc.nextInt();

        int[][] a = new int[n][m];

        System.out.println("Enter matrix elements:");

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Rotated Matrix:");

        for (int j = 0; j < m; j++) {
            for (int i = n - 1; i >= 0; i--) {
                System.out.print(a[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
