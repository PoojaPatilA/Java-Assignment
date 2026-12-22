package employeePayrollManagementSystem;

public class Intern extends Employee {
	
	int monthlyStipend;
	//int finalSalary;
	
	public Intern(int employeeID, String employeeName, String department, int monthlyStipend) {
		super(employeeID, employeeName, department);
		
		this.monthlyStipend=monthlyStipend;
	
	}
	
	

	@Override
	public int finalSalary( ) {
		
		 finalSalary= monthlyStipend;
		 
		return finalSalary;
	}

	
}
