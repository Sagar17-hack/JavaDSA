package Arraydsa;

public class fibo {
	public static void main(String[] args) {
		int a = 10;
		int[]  dp = new int[a+1];
		dp[0] = 0;
		dp[1] = 1;
		System.out.print(dp[0]+" ");
		System.out.print(dp[1]+" ");
		
		for(int i = 2 ; i <= a; i++) {
			dp[i] = dp[i-1] + dp[i-2];
			System.out.print(dp[i]+" ");
			
		}
		System.out.println();
		fibi(15);
		
		
	}

	public static int fibi(int n) {
		if(n <= 1)
		return n;
		int a = 0 ,b = 1;
		System.out.print(a+" ");
		System.out.print(b+" ");
		for(int i = 2; i<=n;i++) {
			int next = a+b;
			System.out.print(next+" ");
			a = b;
			b = next;
			
		}
		return b;
		
	}
	
}
