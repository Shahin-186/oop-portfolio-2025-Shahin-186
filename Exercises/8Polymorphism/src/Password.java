
public class Password implements Encryptable {
    private String password;

    public Password(String password) {
        this.password = password;
    }


    public void encrypt() {
        StringBuilder encryptedPassword = new StringBuilder(password);
        password = encryptedPassword.reverse().toString();
    }


    public String decrypt() {
        StringBuilder decryptedPassword = new StringBuilder(password);
        return decryptedPassword.reverse().toString();
    }

    public String getPassword() {
        return password;
    }
}
