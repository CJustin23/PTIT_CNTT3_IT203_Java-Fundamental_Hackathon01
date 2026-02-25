import java.util.Scanner;
public class Bai03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập số phần tử của mảng A: ");
        int n = sc.nextInt();
        int[] A = new int[n];
        System.out.println("Nhập các phần tử của mảng A:");
        for (int i = 0; i < n; i++) {
            A[i] = sc.nextInt();
        }
        System.out.print("Nhập số phần tử của mảng B: ");
        int m = sc.nextInt();
        int[] B = new int[m];
        System.out.println("Nhập các phần tử của mảng B:");
        for (int i = 0; i < m; i++) {
            B[i] = sc.nextInt();
        }
        System.out.println("");
        for (int i = 0; i < n; i++) {
            int countA = 0;
            boolean foundInB = false;
            for (int j = 0; j < n; j++) {
                if (A[i] == A[j]) {
                    countA++;
                }
            }
            if (countA == 1) {
                for (int k = 0; k < m; k++) {
                    if (A[i] == B[k]) {
                        foundInB = true;
                        break;
                    }
                }
                if (!foundInB) {
                    System.out.print(A[i] + " ");
                }
            }
        }
    }
}