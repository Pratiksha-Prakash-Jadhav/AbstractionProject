package Abstraction;

import java.util.Scanner;

public class Demo {

	public static void main(String[] args) {

		Scanner scanner=new Scanner(System.in);
		System.out.println("Please Choice Options");
		System.out.println("1.HR Salary");
		System.out.println("2.Manager Salary");
		
		int choice=scanner.nextInt();
//		System.out.println("Your Choice is: "+choice);
		Employee employee;
		
		
		if(choice==1)
		{
	    employee=new HR(10000);
		}
		else if(choice==2)
		{
		employee=new Manager(10000);
		}
		else
		{
			System.out.println("Invalid Choice");
		}
	}

}
