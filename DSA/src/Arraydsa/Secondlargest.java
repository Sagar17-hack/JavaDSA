package Arraydsa;

import java.util.Arrays;

public class Secondlargest {

	public static void main(String[] args) {
			int arr[] = {55,66,98,54,64,69,52,2};
			int lagrest = Integer.MIN_VALUE;
			int secondlag = Integer.MIN_VALUE;
			for(int i = 0; i < arr.length ; i ++) {
				if (arr[i] > lagrest) {
					lagrest = arr[i];
				}
				else if(arr[i] > secondlag && arr[i] != lagrest) {
					secondlag = arr[i];
				}
			}
			if (secondlag == Integer.MIN_VALUE) {
				System.out.print("Nhi hai bhai");
			}
			else {
				System.out.print("Secondlag" +  " "+ secondlag);
			}
}
}
