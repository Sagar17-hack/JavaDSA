package Arraydsa;

public class Selectionsort {
		public static void selectionsort(int arr[]) {
			int n = arr.length;
			int temp = 0;
			int i = 0;
			
			while(i < n-1) {
				int minIndex = i;
				int j = i + 1;
				while(j <n) {
					if(arr[j] < arr[minIndex]) {
						minIndex = j;
					}
					j++;
				}
				temp = arr[i];
				arr[i] = arr[minIndex];
				arr[minIndex]  = temp;
				i++;
				
			}
			
		}
		public static void main(String[]args) {
			int arr[] = {10,2,7,1,0,6,9,44,61};
			selectionsort(arr);
			for(int i = 0 ; i < arr.length;i ++) {
				System.out.print(arr[i]+" ");
			}
		}
}
