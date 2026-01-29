import java.util.Random;
import java.util.Scanner;

public class Dice {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Random rand = new Random();

        System.out.print("How many sides does die 1 have? ");
        int sidesDie1 = scanner.nextInt();
        System.out.print("How many sides does die 2 have? ");
        int sidesDie2 = scanner.nextInt();


        int sumDie1 = 0, sumDie2 = 0;


        for (int i = 1; i <= 3; i++) {
            int rollDie1 = rand.nextInt(sidesDie1) + 1;
            int rollDie2 = rand.nextInt(sidesDie2) + 1;


            System.out.println("Die 1 " + i + " roll = " + rollDie1 + ".");
            System.out.println("Die 2 " + i + " roll = " + rollDie2 + ".");


            sumDie1 += rollDie1;
            sumDie2 += rollDie2;
        }


        double avgDie1 = sumDie1 / 3.0;
        double avgDie2 = sumDie2 / 3.0;

        System.out.println("Die 1 rolled a total of " + sumDie1 + " and rolled " + avgDie1 + " on average.");
        System.out.println("Die 2 rolled a total of " + sumDie2 + " and rolled " + avgDie2 + " on average.");

        scanner.close();
    }
}
