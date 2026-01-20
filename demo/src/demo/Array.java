package demo;

public class Array {
	
	public static void main(String[] args) {
		int[] a = {1,2,3,12,1,15,11};
		int[] roa= rotate(a,22);
		for(int i=0;i<roa.length; i++) {
			System.out.println(roa[i]);
			
		}
//		System.out.println(rotate(a,2));
	}
	
	public static int largestNum(int[] a) {
		
		int largestNumber=a[0];
		for(int i =1; i<a.length; i++) {
			if(largestNumber<a[i]) {
				largestNumber=a[i];
			}
			
		}
		
		return largestNumber;
	}
	
	public static int smallestNum(int[] a) {
		int smallestNumber =a[0];
		
		for(int i=1; i<a.length; i++) {
			if(smallestNumber>a[i]) {
				smallestNumber=a[i];
				
			}
		}
		return smallestNumber;
	}
	
	public static int[] rotate(int[] a,int k) {
		k = k % a.length;
		int[] roatedArray = new int[a.length];
		int position=0;
		for(int i=k; i<a.length; i++) {
			roatedArray[position]=a[i];
			position++;
		}
		for(int j=0; j<k; j++) {
			roatedArray[position]=a[j];
			position++;
		}
		return roatedArray;	
	}
	
//	public static void x1  

}
