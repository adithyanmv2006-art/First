import java.util.Scanner;

public class Average{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int a;
		int b;
		int c;
		int sum;
		int avg;
		
		//ASK USER TO INPUT TWO NUMBERS
		System.out.print("Enter three numbers:");

		//GETTING INPUT
		a=sc.nextInt();
		b=sc.nextInt();
		c=sc.nextInt();

		sum=a+b+c;
		avg=sum/3;

		//PRINT THE RESULT
		System.out.print("The average of three given numbers is : "+avg);
	}
}