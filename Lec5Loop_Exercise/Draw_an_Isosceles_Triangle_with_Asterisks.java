
package Lec5Loop_Exercise;
import java.util.Scanner;

public class Draw_an_Isosceles_Triangle_with_Asterisks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chieu cao: ");
        int h = sc.nextInt();

        for (int i = 1; i <= h; i++) {
          
            for (int s = 1; s <= h - i; s++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= (2 * i - 1); j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}
