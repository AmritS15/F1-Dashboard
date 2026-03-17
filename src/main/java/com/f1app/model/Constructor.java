package com.f1app.model;

/**
 * Represents a Formula One constructor (team) with their championship standing.
 */
public class Constructor {
    private final int position;
    private final String name;
    private final int points;
    private final int wins;
    private final String driver1;
    private final String driver2;

    public Constructor(int position, String name, int points, int wins) {
        this(position, name, points, wins, "", "");
    }

    public Constructor(int position, String name, int points, int wins, String driver1, String driver2) {
        this.position = position;
        this.name = name;
        this.points = points;
        this.wins = wins;
        this.driver1 = driver1;
        this.driver2 = driver2;
    }

    public int getPosition() { return position; }
    public String getName() { return name; }
    public int getPoints() { return points; }
    public int getWins() { return wins; }
    public String getDriver1() { return driver1; }
    public String getDriver2() { return driver2; }
}
