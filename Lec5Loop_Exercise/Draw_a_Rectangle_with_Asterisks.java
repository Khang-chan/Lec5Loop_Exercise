
package Lec5Loop_Exercise;
import java.util.Scanner;

public class Draw_a_Rectangle_with_Asterisks {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chieu cao: ");
        int h = sc.nextInt();
        System.out.print("Nhap chieu rong: ");
        int w = sc.nextInt();

        for(int i = 0; i < h; i++){
            for(int z = 0; z < w; z++){
                System.out.print("*  ");
            }
            System.out.println();
        }
    }
}

