package me.v.mathproject.question.impl;

import me.v.mathproject.question.Question;
import me.v.mathproject.utils.NumberUtil;

public class MultipicationQuestion extends Question {

    @Override
    public double getAnswer() {
        return NumberUtil.product(this.nums);
    }

    public MultipicationQuestion(int min, int max, int amount) {
        super(min, max, amount, "*");
    }
}
