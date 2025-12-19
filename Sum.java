import java.util.Scanner;
public class Sum{
	public static void main(String[] args){
		
		Scanner sc=new Scanner(System.in);
		
		int a;
		int b;
		int sum;

		//ASK USER TO INPUT TWO NUMBERS
		System.out.print("Enter two numbers:");

		//GETTING INPUT
		a=sc.nextInt();
		b=sc.nextInt();

		sum=a+b;
		
		//PRINT THE RESULT
		System.out.print("The sum of two given numbers is : "+sum);
	} 
}