import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Main {

    public static void main(String[] args) {
        System.out.println(findLargestSub(1428, 2).toString());
    }

    private static List findLargestSub(int seq, int k) {
        return findLargestSub(0, seq, k, 0);
    }

    private static List findLargestSub(int largestSoFar, String seq, int k, int i) {

    }
}
