import java.util.Scanner;

public class else_if_demo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int num1,num2,num3;
		Scanner sc =new Scanner(System.in);
		System.out.println("Enter 3 no.");
		num1=sc.nextInt();
		num2=sc.nextInt();
		num3=sc.nextInt();
		
		if(num1>num2 && num1>num3)
		{
			System.out.println("Num1 is graeetr"+ num1);
		}
		else if (num2>num1 && num2>num3)
		{
			System.out.println("num2 is graeter "+num2);
		}
		else
		{
			System.out.println("Num3 is graeter"+num3);
		}
		
		
		
	}

}
