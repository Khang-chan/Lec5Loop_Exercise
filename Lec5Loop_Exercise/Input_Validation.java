
package Lec5Loop_Exercise;
import java.util.Scanner;

public class Input_Validation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;

        do {
            System.out.print("Nhap so (1-10): ");
            num = sc.nextInt();
            if (num < 1 || num > 10) {
                System.out.println("Sai! Nhap lai.");
            }
        } while (num < 1 || num > 10);

        System.out.println("Ban đa nhap: " + num);
    }
}

