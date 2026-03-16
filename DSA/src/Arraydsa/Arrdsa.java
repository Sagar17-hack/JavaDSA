package Arraydsa;

public class Arrdsa {
	public static void main(String[] args) {
		int arr[] = {10,50,60,65,98,25};
		int max = arr[0];
		int i = 1 ;
		while( i < arr.length) {
			if(arr[i] > max) {
				max = arr[i];
			}
			i = i + 1;
		}
		
		System.out.println(max);
		}
	}


