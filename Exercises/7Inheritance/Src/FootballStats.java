public class FootballStats extends PlayerStats {
    int goals;
    int assists;

    public FootballStats(String name, int playerNumber, int goals, int assists) {
        super(name, playerNumber); // Calling the base class constructor
        this.goals = goals;
        this.assists = assists;
    }

    public void displayStats() {
        displayInfo();  // Calling the base class method
        System.out.println("Goals: " + goals + ", Assists: " + assists);
    }
}
