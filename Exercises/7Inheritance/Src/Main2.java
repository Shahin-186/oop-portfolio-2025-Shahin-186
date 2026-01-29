public class Main2 {
    public static void main(String[] args) {

        FootballStats footballPlayer = new FootballStats("John", 10, 25, 15);


        CricketStats cricketPlayer = new CricketStats("Dave", 25, 1200, 45);


        System.out.println("Football Player Stats:");
        footballPlayer.displayStats();


        System.out.println("\nCricket Player Stats:");
        cricketPlayer.displayStats();
    }
}
