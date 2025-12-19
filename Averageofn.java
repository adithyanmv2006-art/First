import java.util.Scanner;

public class Averageofn{
	public static void main(String[] args){
	Scanner sc=new Scanner(System.in);
	int n;
	int a;
	int sum=0;
	int avg;
	
	System.out.print("Enter the no of elements:");
	n=sc.nextInt();
	
	for(int i=0;i<n;i++){
		System.out.print("Enter the number:");
		a=sc.nextInt();
		sum+=a;
		
	}
	avg=sum/n;
	//PRINT THE RESULT
	System.out.print("The average of the given numbers is : "+avg);

	
	}
	
}