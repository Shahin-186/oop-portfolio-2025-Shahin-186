
public class Secret implements Encryptable {
    private String message;

    public Secret(String message) {
        this.message = message;
    }

    public void encrypt() {
        StringBuilder encryptedMessage = new StringBuilder();
        for (int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);
            if (Character.isLetter(c)) {
                char shift = (char) (c + 3);
                encryptedMessage.append(shift);
            } else {
                encryptedMessage.append(c);
            }
        }
        message = encryptedMessage.toString();
    }


    public String decrypt() {
        StringBuilder decryptedMessage = new StringBuilder();
        for (int i = 0; i < message.length(); i++) {
            char c = message.charAt(i);
            if (Character.isLetter(c)) {
                char shift = (char) (c - 3);
                decryptedMessage.append(shift);
            } else {
                decryptedMessage.append(c);
            }
        }
        return decryptedMessage.toString();
    }

    public String getMessage() {
        return message;
    }
}
