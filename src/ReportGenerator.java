import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;
import java.util.concurrent.*;

public class ReportGenerator {

    public static void generateReport1(List<Score> scores) throws IOException {
        System.out.println("Generating Report 1: All Players That Have Made At Least One Score...");

        Set<String> playerWithScores = new HashSet<>();
        for (Score score : scores) {
            playerWithScores.add(score.getPlayerName());
        }

        StringBuilder csvContent = new StringBuilder();
        csvContent.append("Player Name\n");

        List<String> sortedPlayers = new ArrayList<>(playerWithScores);
        sortedPlayers.sort(String::compareTo);

        for (String player : sortedPlayers) {
            csvContent.append(player).append("\n");
        }

        Files.write(Paths.get("report_1_players_with_scores.csv"), csvContent.toString().getBytes());
        System.out.println("✓ Report 1 saved to: report_1_players_with_scores.csv");
    }

    public static void generateReport2(List<Score> scores) throws IOException {
        System.out.println("Generating Report 2: Player With Most Scores Against One Team...");

        Map<String, Map<String, Integer>> playerTeamScores = new HashMap<>();

        for (Score score : scores) {
            playerTeamScores.putIfAbsent(score.getPlayerName(), new HashMap<>());
            Map<String, Integer> teamScores = playerTeamScores.get(score.getPlayerName());
            teamScores.put(score.getTeamName(), teamScores.getOrDefault(score.getTeamName(), 0) + 1);
        }

        String topPlayer = null;
        String topTeam = null;
        int maxScores = 0;

        for (Map.Entry<String, Map<String, Integer>> entry : playerTeamScores.entrySet()) {
            String player = entry.getKey();
            Map<String, Integer> teamScores = entry.getValue();

            for (Map.Entry<String, Integer> teamEntry : teamScores.entrySet()) {
                String team = teamEntry.getKey();
                int count = teamEntry.getValue();

                if (count > maxScores) {
                    maxScores = count;
                    topPlayer = player;
                    topTeam = team;
                }
            }
        }

        StringBuilder csvContent = new StringBuilder();
        csvContent.append("Player Name,Team Name,Number of Scores\n");
        csvContent.append(topPlayer).append(",").append(topTeam).append(",").append(maxScores).append("\n");

        Files.write(Paths.get("report_2_most_scores_against_team.csv"), csvContent.toString().getBytes());
        System.out.println("✓ Report 2 saved to: report_2_most_scores_against_team.csv");
    }

    public static void generateReport3(List<Score> scores, List<Player> players) throws IOException {
        System.out.println("Generating Report 3: Players With Incorrectly Calculated Scores...");

        Map<String, Integer> actualScores = new HashMap<>();
        for (Score score : scores) {
            actualScores.put(score.getPlayerName(), actualScores.getOrDefault(score.getPlayerName(), 0) + 1);
        }

        List<Player> wrongPlayers = new ArrayList<>();
        for (Player player : players) {
            int expected = player.getExpectedScores();
            int actual = actualScores.getOrDefault(player.getName(), 0);
            if (expected != actual) {
                wrongPlayers.add(player);
            }
        }

        StringBuilder csvContent = new StringBuilder();
        csvContent.append("Player Name,Expected Scores,Actual Scores,Difference\n");

        for (Player player : wrongPlayers) {
            int actual = actualScores.getOrDefault(player.getName(), 0);
            int difference = actual - player.getExpectedScores();
            csvContent.append(player.getName()).append(",")
                    .append(player.getExpectedScores()).append(",")
                    .append(actual).append(",")
                    .append(difference).append("\n");
        }

        Files.write(Paths.get("report_3_incorrect_scores.csv"), csvContent.toString().getBytes());
        System.out.println("✓ Report 3 saved to: report_3_incorrect_scores.csv");
    }

    public static void generateReport4(List<Score> scores) throws Exception {
        System.out.println("Generating Report 4: Player With Most Scores (Using Threads)...");

        Map<String, Integer> scoreCount = new HashMap<>();
        for (Score score : scores) {
            scoreCount.put(score.getPlayerName(), scoreCount.getOrDefault(score.getPlayerName(), 0) + 1);
        }

        ExecutorService executor = Executors.newFixedThreadPool(4);
        List<Future<String>> futures = new ArrayList<>();

        for (Map.Entry<String, Integer> entry : scoreCount.entrySet()) {
            ScoreCounter counter = new ScoreCounter(entry.getKey(), entry.getValue());
            futures.add(executor.submit(counter));
        }

        String topPlayer = null;
        int maxScores = 0;
        List<String[]> results = new ArrayList<>();

        for (Future<String> future : futures) {
            String result = future.get();
            String[] parts = result.split(",");
            String playerName = parts[0];
            int count = Integer.parseInt(parts[1]);
            results.add(new String[]{playerName, String.valueOf(count)});

            if (count > maxScores) {
                maxScores = count;
                topPlayer = playerName;
            }
        }

        executor.shutdown();
        executor.awaitTermination(5, TimeUnit.SECONDS);

        StringBuilder csvContent = new StringBuilder();
        csvContent.append("Player Name,Total Scores\n");

        results.sort((a, b) -> Integer.parseInt(b[1]) - Integer.parseInt(a[1]));

        for (String[] result : results) {
            csvContent.append(result[0]).append(",").append(result[1]).append("\n");
        }

        Files.write(Paths.get("report_4_most_scores_threaded.csv"), csvContent.toString().getBytes());
        System.out.println("✓ Report 4 saved to: report_4_most_scores_threaded.csv");
    }
}