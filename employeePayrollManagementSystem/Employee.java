package employeePayrollManagementSystem;

public abstract class Employee {
	
	
	
	int employeeID;
	String employeeName;
	String department;
	int finalSalary;
	
	public Employee(int employeeID, String employeeName, String department) {
		
		this.employeeID=employeeID;
		this.employeeName=employeeName;
		this.department=department;
	}
	
	

	public abstract int  finalSalary();
	
	
	public void displayDetails() {
		System.out.println(employeeID);
		System.out.println(employeeName);
		System.out.println(department);
		finalSalary();
		System.out.println(finalSalary);
		
	}
		
	
	public void searchEmployee(int employeeID) {
		this.employeeID=employeeID;
		
		
		
	}
		
	
	
	
}

