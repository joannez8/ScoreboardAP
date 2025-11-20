public class Scoreboard {
    private String team1, team2, activeTeam;
    private int score1, score2;

    public Scoreboard(String first, String second) {
        team1 = activeTeam = first;
        team2 = second;
    }

    public void recordPlay(int points) {
        if (points == 0) {
            if (activeTeam.equals(team1)) activeTeam = team2;
            else activeTeam = team1;
        }
        else {
            if (activeTeam.equals(team1)) score1 += points;
            else score2 += points;
        }
    }

    public String getScore() {
        return (score1 + "-" + score2 + "-" + activeTeam);
    }
}