package me.v.mathproject.utils;

import java.util.ArrayList;

public class NumberUtil {
    public static int getRandomNumber(int min, int max) {
        return (int) (Math.random() * (max - min) + min);
    }
    public static int sum(ArrayList<Integer> nums) {
        return nums.stream().reduce(Integer::sum).orElseThrow();
//        int sum = 0;
//        for (int num : nums) sum += num;
//        return sum;
    }

    public static int product(ArrayList<Integer> nums) {
        return nums.stream().reduce((a, b) -> a * b).orElseThrow();
//        int product = 1;
//        for (int num : nums) product *= num;
//        return product;
    }

    public static int difference(ArrayList<Integer> nums) {
        return nums.stream().reduce((a, b) -> a - b).orElseThrow();
//        int difference = nums.get(0);
//        for (int num: nums) difference -= num;
//        return difference;
    }

    public static int quotient(ArrayList<Integer> nums) {
        return nums.stream().reduce((a, b) -> a / b).orElseThrow();
//        int quotient = nums[0];
//        for (int i = 1; i < nums.length; i++) quotient /= nums[i];
//        return quotient;
    }
}
