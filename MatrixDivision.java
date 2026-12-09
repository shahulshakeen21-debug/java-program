
import java.util.Scanner;

public class MatrixDivision {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] a = new int[2][2];
        int[][] b = new int[2][2];
        int[][] div = new int[2][2];

        System.out.println("Enter first matrix:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter second matrix:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                b[i][j] = sc.nextInt();
            }
        }

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                if (b[i][j] != 0) {
                    div[i][j] = a[i][j] / b[i][j];
                } else {
                    System.out.println("Division by zero is not possible.");
                    sc.close();
                    return;
                }
            }
        }

        System.out.println("Division of matrices:");

        for (int i = 0; i < 2; i++) {
            for (int j = 0; j < 2; j++) {
                System.out.print(div[i][j] + " ");
            }
            System.out.println();
        }

        sc.close();
    }
}
