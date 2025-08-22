
package Lec5Loop_Exercise;
import java.util.*;

public class Roll_Doubles {
    public static void main(String[] args) {
        Random rand = new Random();

        int dice1, dice2, count = 0;
        do {
            dice1 = rand.nextInt(6) + 1;
            dice2 = rand.nextInt(6) + 1;
            count++;
            System.out.println("Lan " + count + ": " + dice1 + " va " + dice2);
        } while (dice1 != dice2);

        System.out.println("Đo duoc doi sau " + count + " lan!");
    }
}

