
public class Main {
    public static void main(String[] args) {

        Secret secret = new Secret("Hello World!");
        System.out.println("Original Secret Message: " + secret.getMessage());
        secret.encrypt();
        System.out.println("Encrypted Secret Message: " + secret.getMessage());
        System.out.println("Decrypted Secret Message: " + secret.decrypt());


        Password password = new Password("mySecret123");
        System.out.println("\nOriginal Password: " + password.getPassword());
        password.encrypt();
        System.out.println("Encrypted Password: " + password.getPassword());
        System.out.println("Decrypted Password: " + password.decrypt());
    }
}
