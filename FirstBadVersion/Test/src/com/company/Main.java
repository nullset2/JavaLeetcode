package com.company;

public class Main {

    public static void main(String[] args) {
        System.out.println(firstBadVersion(1));
    }

    public static boolean isBadVersion(int x){
        return x >= 1;
    }

    public static int firstBadVersion(int n) {
        int left = 1;
        int right = n;
        int pivot = 0;

        while (left <= right){
            pivot = (left + right)/2;
            if(isBadVersion(pivot)){
                right = pivot - 1;
            }
            else {
                left = pivot + 1;
            }
        }
        return left;
    }

}
