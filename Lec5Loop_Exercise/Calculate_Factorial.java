
package Lec5Loop_Exercise;
import java.util.Scanner;

public class Calculate_Factorial {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap N: ");
        int N = sc.nextInt();

        long factorial = 1;
        for (int i = 1; i <= N; i++) {
            factorial *= i;
        }

        System.out.println(N + "! = " + factorial);
    }
}

