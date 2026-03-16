package Arraydsa;

public class Bulblesort {
	public static void bulblesort(int arr[]) {
		int n = arr.length;
		int temp = 0;
		int i = 0;
		
		while(i < n) {
			 int j = 0;
			 while(j < n - i - 1) {
				 if(arr[j] > arr[j+1]) {
				 temp = arr[j];
				 arr[j] = arr[j+1];
				 arr[j+1] = temp;
				 }
				 j++;
			 }
			 i++;
		}
		
	}
	public static void main(String[]args) {
		int arr[] = {10,50,2,3,5,8,6,7,60,40};
		bulblesort(arr);
		for(int i = 0;i<arr.length;i++) {
			System.out.print(arr[i]+ " ");
		}
	}
}
