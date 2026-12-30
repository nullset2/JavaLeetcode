import java.util.Arrays;

public class Mergesort2{
	public static void main(String[] args){
		int[] data = {100000, -123, 5, 7, 8, 1002, -320};

		System.out.println(Arrays.toString(sort(data)));
	}

	private static int[] sort(int[] data){
		int n = data.length;
		if(n <= 1) return data;
		int pivot = n/2;

		int[] left = new int[pivot];
		int[] right = new int[n-pivot];

		for(int i = 0; i < left.length; i++){
			left[i] = data[i];
		}

		for(int i = 0; i < right.length; i++){
			right[i] = data[pivot + i];
		}

		return merge(sort(left), sort(right));
	}

	private static int[] merge(int[] left, int[] right){
		int i = 0;
		int j = 0;

		int n = left.length;
		int m = right.length;

		int[] merged = new int[n+m];

		for(int k = 0; k < merged.length; k++){
			if(j >= m || left[i] <= right[j])
				merged[k] = left[i++];
			else
				merged[k] = right[j++];
		}

		return merged;
	}
}