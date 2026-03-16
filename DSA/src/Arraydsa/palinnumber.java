package Arraydsa;
import java.util.Scanner;

public class palinnumber {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		System.out.print("Please the Enter a number you want check");
		int num = sc.nextInt();
		palin(num);
		
		

	}
	public static int palin(int n) {
		int rev = 0;
		int original = n;
		while(n > 0) {
			int digit = n%10;
			rev = rev*10 + digit;
			n = n / 10;
		}
		if(original == rev) {
			System.out.print("Its Palindroam");
		}else {
			System.out.print("Its not a Palindroam");
		}
		return n;
	}

}
