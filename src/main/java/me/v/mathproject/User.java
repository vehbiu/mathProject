package me.v.mathproject;

import java.util.ArrayList;
import java.util.concurrent.Callable;

record Badge(String name, String description, String image, int level) { }

public class User {
    private final Badge[] availableBadges = new Badge[]{
            new Badge("First question", "You have completed your first question", "https://img.freepik.com/free-vector/start_53876-25533.jpg?w=2000", 0),
            new Badge("5 Points", "You have gotten 5 points", "https://upload.wikimedia.org/wikipedia/commons/thumb/5/57/Channel_5_logo_2011.svg/2000px-Channel_5_logo_2011.svg.png", 5),
            new Badge("20 Points", "Nice! You're at 20 points!", "https://previews.123rf.com/images/zamollxis/zamollxis1802/zamollxis180202072/96592396-number-20-isolated-on-white-background.jpg", 20),
            new Badge("25 Points", "A quarter of the way to 100!", "https://t4.ftcdn.net/jpg/03/06/87/47/360_F_306874703_seCKheVos50cDBZfEh3zA9BsGY4xDf3v.jpg", 25),
            new Badge("50 Questions", "Half way to 100...", "https://st3.depositphotos.com/4371877/32356/i/450/depositphotos_323566050-stock-photo-red-glossy-balloon-number-50.jpg", 50),
            new Badge("At 100!", "Get a life", "https://media.istockphoto.com/id/533837393/photo/clown.jpg?s=612x612&w=0&k=20&c=2uitATXPXAq-nNzSYgT1heMsuep3_nSRZqviBAbmhbE=", 100)
    };
    private String name;
    private int score;
    private int wrongAmount;
    private int rightAmount;

    public Badge[] getBadges() {
        // return all badges that are less than or equal to the score
        Badge[] badges = new Badge[availableBadges.length];
        for (int i = 0; i < availableBadges.length; i++) {
            Badge availableBadge = availableBadges[i];
            if (availableBadge.level() <= score) {
                badges[i] = availableBadge;
            }
        }
        return badges;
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
