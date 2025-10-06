//WAP to accept a number from user and if it is even then calculate the square .

import java.util.Scanner;

public class If_demo {

	public static void main(String[] args) 
	{
		int num;
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter a number");
		num=sc.nextInt();
		
		if(num%2==0)
		{
			System.out.println("The square is ="+ num*num);
		}
		
	}

}
