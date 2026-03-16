package Twopointer;

public class Moveszeros {
	public static void main(String[]args) {
		int a[] = {10,5,2,3,8,0,8,0,4,0,7};
		int high = a.length;
		int res = 0;
		
		for(int j = 0; j < a.length;j++) {
				if(a[j] != 0) {
					a[res] = a[j];
					res++ ;
				}
			
		}
		while( res< high) {
			a[res] = 0;
			res++;
		}
		for(int w = 0;w<a.length;w++) {
			System.out.print(a[w]+" ");
		}
	}

}
