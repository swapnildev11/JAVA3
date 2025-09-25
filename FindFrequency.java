package Sep25;

//Q4. Find the Frequency of Each Element in an Array
//Write a program to count how many times each element appears in the array.
//🔹 Test Cases
//Input: {5, 8, 5, 10, 8, 5}
//Output:
//5 → 3 times
//8 → 2 times
//10 → 1 time
//
//Input: {1, 2, 3, 2, 1, 1}
//Output:
//1 → 3 times
//2 → 2 times
//3 → 1 times
//
//Input: {7, 7, 7, 7}
//Output:
//7 → 4 times

public class FindFrequency {

	public static void main(String[] args) {
		int arr[]={5, 8, 5, 10, 8, 5};
		int count=0;
		for(int i=0;i<arr.length;i++) {
			count=0;
			for(int j=0;j<arr.length;j++) {
				if(arr[i]==arr[j]) {
					count++;
					
				}
			}
			System.out.print(i+count+"  ");
		}
		
			
		
		
	}

}
