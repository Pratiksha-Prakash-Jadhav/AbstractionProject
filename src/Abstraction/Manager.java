package Abstraction;

public class Manager extends Employee {

	@Override
	public void printSalary() {
		// TODO Auto-generated method stub
		
	}

	public Manager(double salary)
	{
		System.out.println("Salary of Manager is: "+salary);
		double deductsalary=salary*0.90;
		System.out.println("Manager Salary 20% After Deduction is: "+deductsalary);
	}
}
