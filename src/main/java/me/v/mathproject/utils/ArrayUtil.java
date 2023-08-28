package me.v.mathproject.utils;
//import java.util.ArrayList;


public class ArrayUtil {
    public static <T> T getRandomItem(T[] list) {
        return list[NumberUtil.getRandomNumber(0, list.length)];
    }
}