package Arraydsa;
import java.util.Scanner;

public class Armstrongnum {
	public static void main(String[]agrs) {
		Scanner s = new Scanner(System.in);
		System.out.print("Enter the Number");
		int num = s.nextInt();
		int orignalnum = num;
		int digits = 0;
		int sum = 0;
		int temp = num;
		while(temp >0) {
			digits ++;
			temp = temp/10;
			
		}
		temp = num;
		while(temp>0) {
			int digit = temp%10;
			sum = sum + (int)Math.pow(digit, digits);
			temp = temp /10;
		}
		if(sum == orignalnum) {
			System.out.println("its an Armstrongs");
		}
		else {
			System.out.println("Not an ArmStrongs");
		}
	}
}
