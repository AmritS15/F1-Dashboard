package com.f1app.model;

/**
 * Represents a Formula One driver with their championship standing and statistics.
 */
public class Driver {
    private final int position;
    private final String name;
    private final String team;
    private final int points;
    private final int wins;
    private final int podiums;
    private final int poles;
    private final int fastestLaps;
    private final String nationality;

    public Driver(int position, String name, String team, int points, int wins) {
        this(position, name, team, points, wins, 0, 0, 0, "");
    }

    public Driver(int position, String name, String team, int points, int wins,
                  int podiums, int poles, int fastestLaps, String nationality) {
        this.position = position;
        this.name = name;
        this.team = team;
        this.points = points;
        this.wins = wins;
        this.podiums = podiums;
        this.poles = poles;
        this.fastestLaps = fastestLaps;
        this.nationality = nationality;
    }

    public int getPosition() { return position; }
    public String getName() { return name; }
    public String getTeam() { return team; }
    public int getPoints() { return points; }
    public int getWins() { return wins; }
    public int getPodiums() { return podiums; }
    public int getPoles() { return poles; }
    public int getFastestLaps() { return fastestLaps; }
    public String getNationality() { return nationality; }

    /** Creates a copy with modified points (for what-if scenarios). */
    public Driver withPoints(int newPoints) {
        return new Driver(position, name, team, newPoints, wins, podiums, poles, fastestLaps, nationality);
    }
}
