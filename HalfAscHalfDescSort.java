package Sep25;


//HalfAscHalfDescSort
//Q4. There are 100 elements in an array, Write a program in JAVA
//to arrange first 50 elements of the array in ascending order and 
//rest 50 elements into descending order.
//Sample Input
//12 5 7 2 19   33 1 90 17 45
//Sample Output
//Array after arranging:
//2 5 7 12 19 90 45 33 17 1
import java.util.Scanner;
public class HalfAscHalfDescSort {
public static void main(String args[]) {
	Scanner sc=new Scanner(System.in);
	int arr[]=new int[10]; 
	
	for(int i=0;i<arr.length;i++) {
		arr[i]=sc.nextInt();
	}
	
	for(int i=0;i<arr.length;i++) {
		for(int j=0;j<arr.length-i-1;j++){
			if(j<arr.length/2) {
				
			if(arr[j]>arr[j+1]) {
				int temp=arr[j];
				arr[j]=arr[j+1];
				arr[j+1]=temp;
			}
			
		}
			else {
				if(arr[j]<arr[j+1]) {
					int temp=arr[j];
					arr[j]=arr[j+1];
					arr[j+1]=temp;
				}
			}
			
		}
	}
	for(int i=0;i<arr.length;i++) {
		System.out.print(arr[i]+" ");
	}
}
}
