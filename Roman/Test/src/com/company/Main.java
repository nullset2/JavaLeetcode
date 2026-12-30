package com.company;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        System.out.println(convertToRoman(3999));
    }

    private static Map<Integer, String> ROMAN_SYMBOLS = new HashMap(){};
    private static int BASE = 10;

    static {
        ROMAN_SYMBOLS.put(1, "I");
        ROMAN_SYMBOLS.put(5, "V");
        ROMAN_SYMBOLS.put(10, "X");
        ROMAN_SYMBOLS.put(50, "L");
        ROMAN_SYMBOLS.put(100, "C");
        ROMAN_SYMBOLS.put(500, "D");
        ROMAN_SYMBOLS.put(1000, "M");
    }

    public static String convertToRoman(int num) {
        StringBuilder conversion = new StringBuilder();
        int power = String.valueOf(num).length() - 1;

        while (power >= 0){
            int currentBase = (int) Math.pow(BASE, power);
            int quotient = (num / currentBase);

            if(quotient == 9) {
                conversion.append(ROMAN_SYMBOLS.get(currentBase));
                conversion.append(ROMAN_SYMBOLS.get(currentBase*10));
            } else if (quotient == 5 || quotient == 1){
                conversion.append(ROMAN_SYMBOLS.get(quotient * currentBase));
            } else if (quotient == 4){
                conversion.append(ROMAN_SYMBOLS.get(currentBase));
                conversion.append(ROMAN_SYMBOLS.get(currentBase*5));
            } else if (quotient >= 5) {
                conversion.append(ROMAN_SYMBOLS.get(currentBase * 5));
                for (int i = 0; i < quotient % 5; i++) {
                    conversion.append(ROMAN_SYMBOLS.get(currentBase));
                }
            } else if (quotient > 0){
                for (int i = 0; i < quotient; i++) {
                    conversion.append(ROMAN_SYMBOLS.get(currentBase));
                }
            }
            num = num % currentBase;
            power--;
        }

        return conversion.toString();
    }
}
