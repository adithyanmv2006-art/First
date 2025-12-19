import java.util.Scanner;

public class HCF{
	public static void main(String[] args){
		Scanner sc=new Scanner(System.in);
		int a;
		int b;
		int hcf=1;
		int l;

		System.out.print("Enter the value of a:");
		a=sc.nextInt();

		System.out.print("Enter the value of b:");
		b=sc.nextInt();
		if(a>b){
			l=b;
		}
		else{
			l=a;
		}
		for(int i=1;i<l+1;i++){
			if(a%i==0 && b%i==0){
				hcf=i;
			}
		}

		System.out.print("The HCF of "+a+" and "+b+" is "+hcf);



	}
}
