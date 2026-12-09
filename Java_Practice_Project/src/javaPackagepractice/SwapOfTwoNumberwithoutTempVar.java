package javaPackagepractice;

public class SwapOfTwoNumberwithoutTempVar {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a = 20;
		int b = 30;
		
		System.out.println("Before swapping a: " +a);
		System.out.println("Before swapping b: " +b);
		
		a = a+b; //50
		b = a-b; //20
		a = a-b; //30 11
		
		System.out.println("after swapping a: " +a);
		System.out.println("after swapping b: " +b);

	}

}
