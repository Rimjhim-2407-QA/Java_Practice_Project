package javaPackagepractice;

public class ReverseInteger {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int num = 521;
		int revNum = 0;
		int lastDigit; 
		
		while(num !=0)
		{
			lastDigit = num%10;
			revNum = revNum*10 + lastDigit;
			num = num/10;
			
		}
		
		System.out.println("Reverse integer is : " +revNum);
			
		

	}

}
