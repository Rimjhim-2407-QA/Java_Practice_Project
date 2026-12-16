package javaPackagepractice;

public class FindMissingNumberInArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int arr[] = {1,2,3,5,6,7};
		
		int expectedTotalNum = 7;
		
		//this the sum of expected array included missing number
		int totalSumOfAllNumbers = (expectedTotalNum*(expectedTotalNum+1))/2;
		
		System.out.println(totalSumOfAllNumbers);
		
		//total sum of given array i.e arr[]
		int sum =0;
		
		for(int i=0; i<arr.length; i++) {
			sum = sum + arr[i];
		}
		System.out.println(sum);
		
		int missingNumber = totalSumOfAllNumbers - sum;
		
		System.out.println("the missing number in array is: " +missingNumber);
		
		
		
		

	}

}
