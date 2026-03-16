package greedyalgo;

public class Minpartitioncoin {
	public static void main(String[]args) {
		int n= 75984;
		int currancy[] = {2000,500,200,100,50,20,10,2,1};
		for(int i = 0;i < currancy.length;i++) {
			if(n>= currancy[i]) {
				int notes = n / currancy[i];
				System.out.println(notes + "X" +currancy[i]);
				n = n % currancy[i];
			}
		}
	}
	
}
