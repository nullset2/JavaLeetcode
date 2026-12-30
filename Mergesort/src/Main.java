import java.util.Arrays;

public class Main {

    public static void main(String[] args) {
        System.out.println(Arrays.toString(mergesort(new String[6])));
    }

    private static String[] mergesort(String[] strings) {
        if(strings == null || strings.length <= 1)
            return strings;

        int n = strings.length;
        int mid = n/2;

        String[] left = new String[mid];
        String[] right = new String[n-mid];

        for(int i = 0; i < mid; i++){
            left[i] = strings[i];
        }

        for(int i = 0; i < n-mid; i++){
            right[i] = strings[mid+i];
        }

        return merge(mergesort(left), mergesort(right));
    }

    private static String[] merge(String[] left, String[] right) {
        int i = 0;
        int j = 0;
        int k = 0;
        int n = left.length;
        int m = right.length;
        String[] sorted = new String[n+m];

        while(i < n && j < m){
            if(left[i].compareToIgnoreCase(right[j]) < 0){
                sorted[k++] = left[i++];
            } else{
                sorted[k++] = right[j++];
            }
        }

        if(i == n){
            while(j<m) {
                sorted[k++] = right[j++];
            }
        } else if(j == m){
            while(i<n) {
                sorted[k++] = left[i++];
            }
        }

        return sorted;
    }
}
