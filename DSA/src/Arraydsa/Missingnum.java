package Arraydsa;

public class Missingnum {

	public static int  missingnum(int []arr , int n) {
		int expectedsum = n*(n+1)/2;
		int actualsum = 0;
		for(int i = 0;i < arr.length ;i++) {
			actualsum += arr[i];
		}
		return actualsum - expectedsum ;

	}
	public static void main(String[]args) {
		int arr[] = {1,2,4,5};
		int n = 5;
		int missing = missingnum(arr,n);
		System.out.print("Missingnums" +  missing);
	}

}
