package me.v.mathproject.question;

import me.v.mathproject.utils.NumberUtil;

import java.util.ArrayList;

public abstract class Question {
//    private int min;
//    private int max;
//    private int amount;
protected ArrayList<Integer> nums = new ArrayList<>();
    public int getAnswer() {
        return 0;
    };

    public Question(int min, int max, int amount) {
        for (int i = 0; i < amount; i++) {
            this.nums.add(NumberUtil.getRandomNumber(min, max));
        }
    }

}
