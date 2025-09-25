package Sep25;

//Q2. Find the Smallest and Second Smallest Element in an Array
//Write a program to find the smallest and second smallest element in an integer array.
//If all elements are equal or there is no second smallest element, print “No second smallest element”.
//🔹 Test Cases
//Input: {5, 8, 2, 10, 3}
//Output:
//Smallest = 2
//Second Smallest = 3
//Input: {12, 7, 9, 15, 6}
//Output:
//Smallest = 6
//Second Smallest = 7
//Input: {4, 4, 4, 4}
//Output:
//No second smallest element
public class SecondSmallestNumber {

	public static void main(String[] args) {
		int arr[]={4, 4, 4, 4};
		int small=arr[0];
		int seconds=-1;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]<small) {
				small=arr[i];
			}
		}
		for(int j=0;j<arr.length;j++) {
			if(arr[j]>small) {
				if(seconds==-1 || arr[j]<seconds) {
					seconds=arr[j];
				}
			}
		}
		if(seconds==-1) {
			System.out.println("No second smallest element");
		}
		else {
			System.out.println("Smallest = "+small+" \nSecond Smallest = "+seconds);

		}

	}

}
