
package Lec5Loop_Exercise;
import java.util.Scanner;

public class Calculate_Average_Until_0_is_Entered {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int sum = 0, count = 0, num;
        do {
            System.out.print("Nhap so (0 de dung): ");
            num = sc.nextInt();
            if (num != 0) {
                sum += num;
                count++;
            }
        } while (num != 0);

        if (count > 0) {
            double avg = (double) sum / count;
            System.out.println("Trung binh = " + avg);
        } else {
            System.out.println("Khong co so nao đe tinh.");
        }
    }
}

