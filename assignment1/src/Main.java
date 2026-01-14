import java.util.*;

public class Main {

    public static void main(String[] args) {
        try {
            List<Team> teams = DataLoader.loadTeams("teams.csv");
            List<Player> players = DataLoader.loadPlayers("players.csv");
            List<Score> scores = DataLoader.loadScores("scores.csv");

            System.out.println("=".repeat(70));
            System.out.println("SPORTS LEAGUE REPORT SYSTEM");
            System.out.println("=".repeat(70));
            System.out.println();
            System.out.println("Loading data from CSV files...");
            System.out.println("✓ Teams loaded: " + teams.size());
            System.out.println("✓ Players loaded: " + players.size());
            System.out.println("✓ Scores loaded: " + scores.size());
            System.out.println();

            ReportGenerator.generateReport1(scores);
            System.out.println();
            ReportGenerator.generateReport2(scores);
            System.out.println();
            ReportGenerator.generateReport3(scores, players);
            System.out.println();
            ReportGenerator.generateReport4(scores);

            System.out.println();
            System.out.println("=".repeat(70));
            System.out.println("All reports have been generated successfully!");
            System.out.println("=".repeat(70));

        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
        }
    }
}