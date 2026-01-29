import java.util.Random;
import java.util.Scanner;

public class PinEncryption {
    public static void main(String[] args) {

    Scanner scanner = new Scanner(System.in);


    System.out.print("Enter a 4 digit pin number to encrypt: ");
    int pin = scanner.nextInt();


    String hexPin = Integer.toHexString(pin);


    Random rand = new Random();
    int random1 = rand.nextInt(64536) + 1000;
    int random2 = rand.nextInt(64536) + 1000;

    String hexRandom1 = Integer.toHexString(random1);
    String hexRandom2 = Integer.toHexString(random2);


    String encryptedPin = hexRandom1 + hexPin + hexRandom2;


    System.out.println("Your encrypted pin number is " + encryptedPin + ".");


    scanner.close();
}
}
