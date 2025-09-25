package Sep25;

//Q3. Reverse an Array
//Write a program to reverse the elements of an array.
//🔹 Test Cases
//Input: {5, 8, 2, 10, 3}
//Output: {3, 10, 2, 8, 5}
//Input: {1, 2, 3, 4, 5}
//Output: {5, 4, 3, 2, 1}
//Input: {7, 7, 7}
//Output: {7, 7, 7}

public class ReverseanArray {

	public static void main(String[] args) {
		int arr[]={5, 8, 2, 10, 3};
		int rev[]=new int[arr.length];
		int j=0;
		for(int i=arr.length-1;i>=0;i--) {
			rev[j]=arr[i];
			j++;
		}
		
		for(int i=0;i<rev.length;i++) {
			System.out.print(rev[i]+" ");
		}
	}

}
