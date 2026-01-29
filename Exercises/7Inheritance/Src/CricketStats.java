public class CricketStats extends PlayerStats {
    int runs;
    int wickets;

    // Constructor to initialize cricket player stats
    public CricketStats(String name, int playerNumber, int runs, int wickets) {
        super(name, playerNumber); // Calling the base class constructor
        this.runs = runs;
        this.wickets = wickets;
    }
    public void displayStats() {
        displayInfo();  // Calling the base class method
        System.out.println("Runs: " + runs + ", Wickets: " + wickets);
    }
}
