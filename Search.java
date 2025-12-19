import java.util.Scanner;

public class Search{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int n;
		int key;
		int cur=0;
	
	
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

		//ENTER THE ELEMENT TO BE SEARCHED
		System.out.print("Enter the element to be searhed:");
		key=sc.nextInt();

		//SEARCHING
		for(int i=0;i<n;i++){
			if(arr[i]==key){
				System.out.println("The elemet found!!!!");
				cur=1;
				break;
			}

		}
		if(cur==0){
			System.out.println("The element not found!!!");	
		}

	}

}