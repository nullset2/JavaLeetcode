public class Main {

    public static void main(String[] args) {
	System.out.println(count("alb", new String[] {"aaron", "alberto", "albuquerque", "alfredo", "az", "beto", "bepis"}));
    }

    private static int count(String prefix, String[] strings) {
        if(prefix == null || prefix.isEmpty()){
            return 0;
        }

        int firstElement = binsearchFirst(prefix, strings);
        int lastElement = binsearchLast(prefix, strings);

        if(firstElement == -1 && lastElement == -1){
            return 0;
        }

        return lastElement - firstElement + 1;
    }

    private static int binsearchFirst(String prefix, String[] strings) {
        int n = strings.length;
        int left = 0;
        int right  = n-1;
        int index = -1;

        while(right >= left){
            int pivot = (left + right)/2;
            String current = strings[pivot];
            if(current.startsWith(prefix)){
                if(pivot-1 >= 0 && strings[pivot-1].startsWith(prefix)){
                    right = pivot - 1;
                } else {
                    index = pivot;
                    right = -1;
                }
            } else if(current.compareToIgnoreCase(prefix) > 0){
                right = pivot - 1;
            } else {
                left = pivot + 1;
            }
        }
        return index;
    }

    private static int binsearchLast(String prefix, String[] strings) {
        int n = strings.length;
        int left = 0;
        int right  = n-1;
        int index = -1;

        while(right >= left){
            int pivot = (left + right)/2;
            String current = strings[pivot];
            if(current.startsWith(prefix)){
                if(pivot+1 < n && strings[pivot+1].startsWith(prefix)){
                    left = pivot + 1;
                } else {
                    index = pivot;
                    right = -1;
                }
            } else if(current.compareToIgnoreCase(prefix) < 0){
                left = pivot + 1;
            } else {
                right = pivot - 1;
            }
        }
        return index;
    }
}
