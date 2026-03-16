package Twopointer;
import java.util.Arrays;

public class Removeduplicate {
	public static void main(String[]args) {
		int arr[] = {1,5,2,2,8,9,4,7,6,2,7}; 
		Arrays.sort(arr);
		int i = 0;
		for(int j = 1;j< arr.length;j++) {
			if(arr[i] != arr[j]) {
				i++;
				arr[i] = arr[j];
			}
		}
		for(int a =0;a<=i;a++) {
			System.out.print(arr[a]+" ");
		}
		
		}
	
}
