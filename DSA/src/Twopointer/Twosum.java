package Twopointer;

public class Twosum {

	public static void main(String[] args) {
		int arr[] = {10,20,30,40,50,60};
		int target = 100;
		int left = 0;
		int right = arr.length -1;
		while(left < right ) {
			int sum = arr[left] + arr[right];
			if(sum == target) {
				System.out.print(left);
				System.out.print(right);
				break;
			}
			else if(sum < target) {
				left ++;
			}
			else {
				right--;
			}
			
		}

	}

}
