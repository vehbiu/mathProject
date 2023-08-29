package me.v.mathproject.question.impl;

import me.v.mathproject.question.Question;
import me.v.mathproject.utils.NumberUtil;

public class AdditionQuestion extends Question {
        @Override
        public double getAnswer() {
            return NumberUtil.sum(this.nums);
        }

        public AdditionQuestion(int min, int max, int amount) {
            super(min, max, amount, "+");
        }
}
