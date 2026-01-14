import java.util.concurrent.Callable;

public class ScoreCounter implements Callable<String> {
    private String playerName;
    private int actualCount;

    public ScoreCounter(String playerName, int actualCount) {
        this.playerName = playerName;
        this.actualCount = actualCount;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public int getActualCount() {
        return actualCount;
    }

    public void setActualCount(int actualCount) {
        this.actualCount = actualCount;
    }

    @Override
    public String call() {
        return playerName + "," + actualCount;
    }
}