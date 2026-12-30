package com.company;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;

public class Main {

    public static void main(String[] args) {
        System.out.println(search(new int[] {-1,0,3,5,9,12}, 12));
    }

    public static int search(int[] nums, int target) {
        int n = nums.length;
        int left = 0;
        int right = n-1;

        while(left <= right) {
            int pivot = (left + right)/2;
            if(target == nums[pivot]) return pivot;
            else if (target > nums[pivot]){
                left = pivot+1;
            } else {
                right = pivot-1;
            }
        }
        return -1;
    }

}
