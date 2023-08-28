package me.v.mathproject.question.impl;

import me.v.mathproject.question.Question;
import me.v.mathproject.utils.NumberUtil;

public class DifferenceQuestion extends Question {
        @Override
        public int getAnswer() {
            return NumberUtil.difference(this.nums);
        }

        public DifferenceQuestion(int min, int max, int amount) {
            super(min, max, amount);
        }
}
