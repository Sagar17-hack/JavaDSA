package Arraydsa;

public class ReversInt {
	 
	    public static void main(String[] args) {
	        int num = -456;
	        int rev = 0;
	        int sign = num < 0 ? -1 : 1;

	        num = Math.abs(num);

	        while (num != 0) {
	            rev = rev * 10 + num % 10;
	            num /= 10;
	        }

	        System.out.println("Reversed: " + (rev * sign));
	    }
	}



