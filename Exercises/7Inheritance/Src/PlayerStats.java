public class PlayerStats {
    String name;
    int playerNumber;


    public PlayerStats(String name, int playerNumber) {
        this.name = name;
        this.playerNumber = playerNumber;
    }

    public void displayInfo() {
        System.out.println("Player Name: " + name + ", Player Number: " + playerNumber);
    }
}
