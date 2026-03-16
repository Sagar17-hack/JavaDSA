package Arraydsa;

public class ReversArray {
	public static void main(String[]args) {
		int arr[] = {10,50,60,70,80,90,100};
		int left = 0 ;
		int right = arr.length -1;
		while(left < right) {
			int temp = 0;
			temp = arr[left];
			arr[left] = arr[right];
			arr[right] = temp ;
			left ++;
			right --;
		}
		for(int i = 0 ; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}
	}
}
