package org.example.model;

public class CricketEvent {

    private int runs;
    private int wicket;
    private String commentary;
    private int over;
    private int balls;

    public int getRuns() {
        return runs;
    }

    public CricketEvent setRuns(int runs) {
        this.runs = runs;
        return this;
    }

    public int getWicket() {
        return wicket;
    }

    public CricketEvent setWicket(int wicket) {
        this.wicket = wicket;
        return this;
    }

    public String getCommentary() {
        return commentary;
    }

    public CricketEvent setCommentary(String commentary) {
        this.commentary = commentary;
        return this;
    }

    public int getOver() {
        return over;
    }

    public CricketEvent setOver(int over) {
        this.over = over;
        return this;
    }

    public int getBalls() {
        return balls;
    }

    public CricketEvent setBalls(int balls) {
        this.balls = balls;
        return this;
    }
}
