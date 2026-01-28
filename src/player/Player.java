
package player;

public abstract class Player {
    protected String name;
    protected String id;
    protected int score;
    protected String team;
    protected String position;

    public Player(String name, String id, int score, String team, String position) {
        this.name = name;
        this.id = id;
        this.score = score;
        this.team = team;
        this.position = position;
    }

    public abstract String getCategory();

    public String getName() {
        return name;
    }

    public String getId() {
        return id;
    }

    public int getScore() {
        return score;
    }

    public String getTeam() {
        return team;
    }

    public String getPosition() {
        return position;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setId(String id) {
        this.id = id;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    @Override
    public String toString() {
        return "Name: " + name + ", ID: " + id + ", Score: " + score + ", Team: " + team + ", Position: " + position;
    }
}
