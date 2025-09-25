package Sep25;

//SumOddEvenPositions
//Q1. Accept 10 numbers into an array and then calculate the sum of numbers present in odd positions and even positions respectively.
//Sample Input
//1 2 3 4 5 6 7 8 9 10
//Sample Output
//Sum of numbers at odd positions = 25
//Sum of numbers at even positions = 30

import java.util.Scanner;
class SumOddEvenPositions{
public static void main(String args[]){
    Scanner sc=new Scanner(System.in);
    int arr[]=new int[10];
    for(int i=0;i<arr.length;i++){
        arr[i]=sc.nextInt();
    }
    int oddsum=0;
    int evensum=0;
    for(int i=0;i<arr.length;i++){
       if((i+1)%2==0){
        evensum+=arr[i];
       }
       else{
        oddsum+=arr[i];
       }
    }
    System.out.println("Sum of numbers at odd positions = "+oddsum);
    System.out.println("Sum of numbers at even positions = "+evensum);
}
}
