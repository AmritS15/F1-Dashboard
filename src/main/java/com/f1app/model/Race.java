package com.f1app.model;

/**
 * Represents a Formula One Grand Prix race in the season calendar.
 */
public class Race {
    private final int round;
    private final String grandPrix;
    private final String location;
    private final String date;
    private final String winner;

    public Race(int round, String grandPrix, String location, String date, String winner) {
        this.round = round;
        this.grandPrix = grandPrix;
        this.location = location;
        this.date = date;
        this.winner = winner;
    }

    public int getRound() {
        return round;
    }

    public String getGrandPrix() {
        return grandPrix;
    }

    public String getLocation() {
        return location;
    }

    public String getDate() {
        return date;
    }

    public String getWinner() {
        return winner;
    }
}
