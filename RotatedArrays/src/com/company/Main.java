package com.company;

import java.util.*;

public class Main {

    public static void main(String[] args) {
        System.out.println(Arrays.toString(rotate(new int[]{1,2,3,4,5,6,7}, 1)));
    }

    public static boolean isBadVersion(int x){
        return x >= 1;
    }

    public static int[] rotate(int[] nums, int k) {
        int n = nums.length;
        int[] copy = new int[n];

        for(int i = 0; i < n; i++)
            copy[i] = nums[i];

        for(int i = 0; i < n; i++)
            nums[(i+k)% n] = copy[i];

        return nums;
    }

}
