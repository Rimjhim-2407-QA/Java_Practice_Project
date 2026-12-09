package javaPackagepractice;
 
//Swapping of two number using temporary variable.
public class SwapOfTwoNumberSol1 {
	public static void main(String[] args) {
		
		int a = 10;
		int b = 30;
		
		System.out.println("Before swapping a: " +a);
		System.out.println("Before swapping b: " +b);
		int temp;
		
		temp = a;
		a = b;
		b= temp; 
		
		System.out.println("after swapping a: " +a);
		System.out.println("after swapping b: " +b);
		
		
		
	}

}
