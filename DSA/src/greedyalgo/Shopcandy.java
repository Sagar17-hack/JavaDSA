package greedyalgo;

import java.util.Arrays;

public class Shopcandy {
	public static void main(String[] args) {
		int candies[] = {5,6,4,8,1,2};
		int k = 2;
		Arrays.sort(candies);
		int n = candies.length;
		int min = 0, max =0;
		for(int i = 0;i<n;i+=(k+1)) {
			min += candies[i];
//			
			
		}
		
		for(int i =n-1; i>=0;i-=(k+1)) {
			max+=candies[i];
//			
		}
		System.out.println("min"+min);
		System.out.println(max);
		
	}

}
