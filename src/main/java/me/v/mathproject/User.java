package me.v.mathproject;

import java.util.ArrayList;

public class User {
    private final User instance;
    private String name;
    private int score;
    private int wrongAmount;
    private int rightAmount;
    private ArrayList<String> badges;

    public User getInstance() {
        if (instance == null) {
            throw new NullPointerException("User instance is null");
        }
        return instance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public User(String name) {
        this.name = name;
        this.score = 0;
        this.wrongAmount = 0;
        this.rightAmount = 0;
        this.instance = this;
    }

    public int getScore() {
        return score;
    }

    public void addScore(int amount) {
        this.score += amount;
    }

    public void removeScore(int amount) {
        this.score -= amount;
    }

    public int getWrongAmount() {
        return wrongAmount;
    }

    public void addWrong() {
        this.wrongAmount++;
    }

    public int getRightAmount() {
        return rightAmount;
    }

    public void addRight() {
        this.rightAmount++;
    }


}
