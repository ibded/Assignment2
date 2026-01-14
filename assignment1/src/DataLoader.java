import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class DataLoader {

    public static List<Team> loadTeams(String filename) throws IOException {
        List<Team> teams = new ArrayList<>();
        List<String> lines = Files.readAllLines(Paths.get(filename));
        boolean isFirstLine = true;
        for (String line : lines) {
            if (isFirstLine) {
                isFirstLine = false;
                continue;
            }
            if (!line.trim().isEmpty()) {
                teams.add(new Team(line.trim()));
            }
        }
        return teams;
    }

    public static List<Player> loadPlayers(String filename) throws IOException {
        List<Player> players = new ArrayList<>();
        List<String> lines = Files.readAllLines(Paths.get(filename));
        boolean isFirstLine = true;
        for (String line : lines) {
            if (isFirstLine) {
                isFirstLine = false;
                continue;
            }
            if (!line.trim().isEmpty()) {
                String[] parts = line.split(",");
                String name = parts[0].trim();
                int scores = Integer.parseInt(parts[1].trim());
                players.add(new Player(name, scores));
            }
        }
        return players;
    }

    public static List<Score> loadScores(String filename) throws IOException {
        List<Score> scores = new ArrayList<>();
        List<String> lines = Files.readAllLines(Paths.get(filename));
        boolean isFirstLine = true;
        for (String line : lines) {
            if (isFirstLine) {
                isFirstLine = false;
                continue;
            }
            if (!line.trim().isEmpty()) {
                String[] parts = line.split(",");
                String playerName = parts[0].trim();
                String teamName = parts[1].trim();
                scores.add(new Score(playerName, teamName));
            }
        }
        return scores;
    }
}