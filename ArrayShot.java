package Sep25;

//Array_Sort
//Q2. Write a program to accept 10 numbers in an array and sort it in ascending order.
//Sample Input
//12 5 7 2 19 11 25 4 9 15
//Sample Output
//Numbers in ascending order:
//2 4 5 7 9 11 12 15 19 25

import java.util.Scanner;
class Array_Sort{
    public static void main(String args[]){
        Scanner sc=new Scanner(System.in);
        int arr[]=new int[10];
        for(int i=0;i<arr.length;i++){
            arr[i]=sc.nextInt();
        }
        for(int i=0;i<arr.length;i++){
            for(int j=0;j<arr.length-1-i;j++){
                if(arr[j]>arr[j+1]){
                    int temp=arr[j];
                    arr[j]=arr[j+1];
                    arr[j+1]=temp;
                }
            }
        }
        System.out.println("Numbers in ascending order:");
        for(int i=0;i<arr.length;i++){
            System.out.print(arr[i]);
        }
    }
}