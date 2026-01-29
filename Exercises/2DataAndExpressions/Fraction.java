import java.util.Scanner;

public class Fraction{
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the numerator(top number): ");
        int numerator = scanner.nextInt();

        System.out.print("Enter the denominator(bottom number): ");
        int denominator = scanner.nextInt();

        double decimalEquivalent = (double) numerator / denominator;
        System.out.println("The decimal equivalent of " + numerator + "/" + denominator + " is: " + decimalEquivalent);

        scanner.close();
    }
}
