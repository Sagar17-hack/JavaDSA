package Arraydsa;

public class DutchFlag {

	public static void main(String[] args) {
		int a[]= {0,2,1,0,0,2,1,1,1,2,2,0,0,1,0,0,2,0,0,1,1,0};
		int low = 0;
		int mid = 0;
		int high = a.length - 1;
			while(mid <= high) {
				if(a[mid]== 0) {
					int temp =0;
					a[temp] = a[mid];
					a[mid] = a[low];
					a[low] = temp;
					low ++;
					mid++;
				}
				else if(a[mid]==1) {
					mid +=1;
				}
				else{
						int temp = 0;
						a[temp] = a[ mid];
						a[mid] = a[high];
						a[high] = a[temp];
						high --;
						
				}
				
			}
		for(int i =0 ; i<a.length; i++) {
			System.out.print(a[i]+" ");

		}


	}

}

