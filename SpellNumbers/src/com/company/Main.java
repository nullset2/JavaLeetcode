package com.company;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        System.out.println(spellOutNumber(30));
    }

    public static Map<Integer, String> SPELLING = new HashMap<>();
    public static int BASE = 10;

    static {
        SPELLING.put(1, "one");
        SPELLING.put(2, "two");
        SPELLING.put(3, "three");
        SPELLING.put(4, "four");
        SPELLING.put(5, "five");
        SPELLING.put(6, "six");
        SPELLING.put(7, "seven");
        SPELLING.put(8, "eight");
        SPELLING.put(9, "nine");
        SPELLING.put(10, "ten");
        SPELLING.put(11, "eleven");
        SPELLING.put(12, "twelve");
        SPELLING.put(13, "thirteen");
        SPELLING.put(14, "fourteen");
        SPELLING.put(15, "fifteen");
        SPELLING.put(16, "sixteen");
        SPELLING.put(17, "seventeen");
        SPELLING.put(18, "eighteen");
        SPELLING.put(19, "nineteen");
        SPELLING.put(20, "twenty");
        SPELLING.put(30, "thirty");
        SPELLING.put(40, "forty");
        SPELLING.put(50, "fifty");
        SPELLING.put(60, "sixty");
        SPELLING.put(70, "seventy");
        SPELLING.put(80, "eighty");
        SPELLING.put(90, "ninety");
        SPELLING.put(100, "hundred");
        SPELLING.put(1000, "thousand");
        SPELLING.put(1000000, "million");
        SPELLING.put(10000000, "billion");
        SPELLING.put(100000000, "trillion");
    }

    public static String spellOutNumber(int num) {
        StringBuilder stringBuilder = new StringBuilder();
        int currentPower = String.valueOf(num).length()-1;
        while(currentPower >= 0) {
            int powerOfTen = (int) Math.pow(BASE, currentPower);
            int quotient = (num / powerOfTen);
            if(SPELLING.containsKey(num)){
                stringBuilder.append(SPELLING.get(num));
                currentPower = currentPower - 2;
            } else if(SPELLING.containsKey(quotient * powerOfTen)){
                stringBuilder.append(SPELLING.get(quotient * powerOfTen));
            } else {
                stringBuilder.append(SPELLING.get(quotient));
                stringBuilder.append(" ");
                stringBuilder.append(SPELLING.get(powerOfTen));
            }
            stringBuilder.append(" ");
            num = num % powerOfTen;
            currentPower--;
        }
        return stringBuilder.toString();
    }
}
