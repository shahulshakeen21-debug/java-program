import java.util.Scanner;

public class MatricSubtraction {
    public static void main(String[]args){
Scanner sc = new Scanner(System.in);
int[][] a = new int[2][2];
int[][] b = new int[2][2];
int[][] diff = new int[2][2];
System.out.println(" Enter first matrix:");
for(int i = 0; i<2;i++){
for(int j = 0; j<2;j++){
    a[i][j] = sc.nexInt();
    }
}
System.out.println(" Enter second matrix:");
for(int i = 0; i < 2; i++){
for(int j = 0; j < 2; j++){
    b[i][j] = sc.nexInt();
}
}
for(int i = 0; i < 2; i++){
    for(int j = 0; j < 2; j++){
diff[a][b] = a[i] [j] - b[i] [j];
System.out.println("Difference matrix is:");
for(int i = 0; i < 2; i++){
    for(int j = 0; j < 2; j++){
        System.out.print(" "+diff[i][j]);
    }
}
    }
}