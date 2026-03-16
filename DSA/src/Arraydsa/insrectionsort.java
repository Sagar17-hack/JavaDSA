package Arraydsa;

public class insrectionsort {

	public static void insertionsort(int arr[]) {
		int n = arr.length;
		int i = 0;
		while(i< n) {
			int key = arr[i];
			int j = i - 1;
			while(j>= 0 && arr[j] >= key) { 
					arr[j+1] = arr[j];
					j--;
				
			}
			arr[j+1] = key;
			i++;
		}

	}
	public static void main(String[]args) {
		int arr[]= {5,60,78,54,62,42,5,2,0,6};
		insertionsort(arr);
		for(int i = 0;i< arr.length;i++) {
			System.out.print(arr[i]+" ");
		}
	}

}
