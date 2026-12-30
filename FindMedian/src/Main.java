import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        System.out.println(findMedianSortedArray(new int[]{1, 2}, new int[]{3, 4, 5, 6}));
    }

    public static double findMedianSortedArray(int[] nums1, int[] nums2) {
        int i = 0;
        int j = 0;
        int k = 0;

        int n = nums1.length;
        int m = nums2.length;
        int[] merged = new int[n+m];
        double ans = 0;

        while(i < n && j < m){
            if(nums1[i] < nums2[j]){
                merged[k++] = nums1[i++];
            } else {
                merged[k++] = nums2[j++];
            }
        }

        if(i == n){
            while(j < m)
                merged[k++] = nums2[j++];
        } else if (j == m){
            while(i < n)
                merged[k++] = nums1[i++];
        }

        if(merged.length % 2 != 0){
            ans = merged[merged.length/2];
        } else{
            ans = (double)(merged[merged.length/2-1] + merged[(merged.length/2)])/2;
        }
        return ans;
    }
}
