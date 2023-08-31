package me.v.mathproject;

import java.util.ArrayList;
import java.util.concurrent.Callable;

record Badge(String name, String description, String image, int level) {
}

public class User {
    private final Badge[] availableBadges = new Badge[]{
            new Badge("First question", "You have completed your first question", "https://img.freepik.com/free-vector/start_53876-25533.jpg?w=2000", 0),
            new Badge("5 Questions", "You have completed 5 questions", "https://upload.wikimedia.org/wikipedia/commons/thumb/5/57/Channel_5_logo_2011.svg/2000px-Channel_5_logo_2011.svg.png", 5),
            new Badge("20 Questions", "Nice! You're at 20 completed questions!", "https://previews.123rf.com/images/zamollxis/zamollxis1802/zamollxis180202072/96592396-number-20-isolated-on-white-background.jpg", 20)
    };
//    private final ArrayList<Badge> badges = new ArrayList<>();
//    private final Badge[] badges = new Badge[availableBadges.length];

//    private final Badge badge = new Badge("a", "b", 13, 15, "https://google.com");
    private String name;
    private int score;
    private int wrongAmount;
    private int rightAmount;

    public Badge[] getBadges() {
        // return all badges that are less than or equal to the score
        
//        for (Badge availableBadge : availableBadges) {
//            if (badges.contains(availableBadge)) continue;
//
//        }
//        for (Badge availableBadge : availableBadges) {
//            if (availableBadge.level() <= score) {
//                badges[availableBadge.level()] = availableBadge;
//            }
//        }
//        return badges;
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
