public class Transactions {
    public static void main(String[] args) {

        Account account1 = new Account("Alice", 12345);


        System.out.println("Account created with just name and account number:");
        System.out.println(account1);

        account1.deposit(500.0);
        System.out.println("After depositing $500:");
        System.out.println(account1);


        account1.withdraw(200.0, 1.5);
        System.out.println("After withdrawing $200 with a $1.50 fee:");
        System.out.println(account1);


        account1.addInterest();
        System.out.println("After adding interest:");
        System.out.println(account1);
    }
}
