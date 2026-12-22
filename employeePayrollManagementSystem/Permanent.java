package employeePayrollManagementSystem;

public class Permanent extends Employee {
	
	
	int monthlyBaseSalary;
	int Bonus;
	//int finalSalary;
	
	Permanent(int employeeID, String employeeName, String department, int monthlyBaseSalary,
	int Bonus){
		
		super(employeeID, employeeName, department);
		
		
		this.monthlyBaseSalary=monthlyBaseSalary;
		this.Bonus=Bonus;
		
	}



	@Override
	public int finalSalary() {
		
			 finalSalary = monthlyBaseSalary + Bonus;
			
			return finalSalary;
	}
	
	
	
	
	
}

									