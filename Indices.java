import java.util.Scanner;

public class Indices{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n;
		int key;
		int sum;
	
	
		System.out.print("Enter the no of elements:");
		n=sc.nextInt();

		int arr[]=new int[n];

		//Accepting array elements from user
		System.out.println("Enter the array elements:");
		for(int i=0;i<n;i++){
			arr[i]=sc.nextInt();

		}
		System.out.print("Enter the sum:");
		sum=sc.nextInt();
		
		for(int i=0;i<n;i++){
			for(int j=i+1;j<n;j++){
				if(arr[i]+arr[j]==sum){
					System.out.println("The indices are "+i+","+j);
				}
			}
		}
	}

}