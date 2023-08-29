package me.v.mathproject.question.impl;

import me.v.mathproject.question.Question;
import me.v.mathproject.utils.NumberUtil;

public class DivisionQuestion extends Question {
    @Override
    public double getAnswer() {
        return NumberUtil.quotient(this.nums);
    }

    public DivisionQuestion(int min, int max, int amount) {
        super(min, max, amount, "/");
    }
}
