package me.v.mathproject.question;

import me.v.mathproject.utils.NumberUtil;

import java.util.ArrayList;

public abstract class Question {
    //    private int min;
//    private int max;
//    private int amount;
    protected ArrayList<Integer> nums = new ArrayList<>();
    private final String operator;

    public String getQuestion() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < this.nums.size(); i++) {
            sb.append(this.nums.get(i));
            if (i != this.nums.size() - 1) {
                sb.append(this.operator);
            }
        }
        return sb.toString();
    };

    public double getAnswer() {
        return 0;
    };

    public Question(int min, int max, int amount, String operator) {
        this.operator = operator;
        for (int i = 0; i < amount; i++) {
            this.nums.add(NumberUtil.getRandomNumber(min, max));
        }
    }

}
