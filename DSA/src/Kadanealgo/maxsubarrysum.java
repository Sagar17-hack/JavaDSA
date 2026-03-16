package Kadanealgo;

public class maxsubarrysum {
	public static long maxsum(int arr[]) {
		long sum = 0;
		long max = 0;
		for(int i = 0;i<arr.length;i++) {
			sum += arr[i];
		}
		if(sum <0) {
			sum = 0;
		}
		if(sum > max) {
			max = sum;
		}
		return max;
		
	}
	public static void main(String[]args) {
		int arr[] = {10,50,60,80,4,-7,50};
		 long result = maxsum(arr);
		System.out.println(result);
	}
}
