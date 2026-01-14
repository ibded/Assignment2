public class Player {
    private String name;
    private int expectedScores;

    public Player(String name, int expectedScores) {
        this.name = name;
        this.expectedScores = expectedScores;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getExpectedScores() {
        return expectedScores;
    }

    @Override
    public String toString() {
        return name + ", " + expectedScores;
    }
}