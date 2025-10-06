//WAP to accept SP and CP from the user and find out profit and loss

import java.util.Scanner;

public class If_else_demo {

	public static void main(String[] args) 
	{
		int sp,cp,res;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter selling price");
		sp=sc.nextInt();
		System.out.println("Enter cost price");
		cp=sc.nextInt();
		
		res=sp-cp;
		
		if(res>0)
		{
			System.out.println("Profit="+res);
		}
		else
		{
			System.out.println("Loss="+ -res);
		}

	}

}
