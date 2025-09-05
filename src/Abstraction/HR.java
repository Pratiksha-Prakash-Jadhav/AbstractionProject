package Abstraction;

public class HR extends Employee {

	@Override
	public void printSalary() {
		// TODO Auto-generated method stub
		
	}
	
	public HR(double salary)
	{
		System.out.println("Salary of HR is: "+salary);
		double deductsalary=salary*0.80;
		System.out.println("HR Salary 20% After Deduction is: "+deductsalary);
	}

}
