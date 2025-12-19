import java.util.Scanner;

public class Array{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n;
		int sum=0;
	
	
		System.out.print("Enter the no of elements:");
		n=sc.nextInt();

		int arr[]=new int[n];

		//Accepting array elements from user
		System.out.println("Enter the array elements:");
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();

		}

		//Print the aray elements
		System.out.println("The array elements are:");
		for(int i=0;i<n;i++){
			System.out.println(arr[i]);

		}

		//Sum of Array elements
		for(int i=0;i<n;i++){
			sum+=arr[i];

		}
		//PRINT THE SUM OF ARRAY ELEMENTS
		System.out.println("The sum of the array elements is: "+sum);



	}

}