
package Lec5Loop_Exercise;
import java.util.Scanner;

public class Draw_a_RightAngled_Triangle {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chieu cao: ");
        int h = sc.nextInt();

        for(int i = 1; i < h; i++){
            for(int z = 1; z <= i; z++){
                System.out.print(z);
            }
            System.out.println();
        }
    }
}

