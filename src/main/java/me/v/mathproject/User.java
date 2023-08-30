package me.v.mathproject;

import java.util.concurrent.Callable;

record Badge(String name, String description, String image) {
}

public class User {
    private final Badge[] badges = new Badge[]{
            new Badge("First question", "You have completed your first question", "https://www.drupal.org/files/project-images/edit%2827117%29.png"),
    };

//    private final Badge badge = new Badge("a", "b", 13, 15, "https://google.com");
    private String name;
    private int score;
    private int wrongAmount;
    private int rightAmount;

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
