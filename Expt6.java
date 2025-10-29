import java.util.*;

class Matrix {
    int A[][], B[][], C[][], T[][];
    int m, n;
    Scanner sc = new Scanner(System.in);

    void read() {
        System.out.print("Enter the row and column size: ");
        m = sc.nextInt();
        n = sc.nextInt();

        A = new int[m][n];
        B = new int[m][n];

        System.out.println("Enter elements for matrix A:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                A[i][j] = sc.nextInt();
            }
        }

        System.out.println("Enter elements for matrix B:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                B[i][j] = sc.nextInt();
            }
        }
    }

    void transpose() {
        T = new int[n][m];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                T[j][i] = A[i][j];
            }
        }
    }

    void sum() {
        C = new int[m][n];
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                C[i][j] = A[i][j] + B[i][j];
            }
        }
    }

    void display() {
        System.out.println("Transpose of matrix A:");
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                System.out.print(T[i][j] + " ");
            }
            System.out.println();
        }

        System.out.println("Addition of matrix A and B:");
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(C[i][j] + " ");
            }
            System.out.println();
        }
    }
}

public class Expt6 {
    public static void main(String[] args) {
        Matrix a = new Matrix();
        a.read();
        a.transpose();
        a.sum();
        a.display();
    }
}