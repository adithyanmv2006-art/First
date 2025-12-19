import java.util.Scanner;

public class Reverse{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int a,temp;
		int b;
		int n=0;

		System.out.print("Enter the value of a:");
		a=sc.nextInt();
		temp=a;
		while(a>0){
			b=a%10;
			a=a/10;
			n=n*10+b;
		}
		System.out.print("The Reverse of "+temp+" is "+n);

		




	}
}
