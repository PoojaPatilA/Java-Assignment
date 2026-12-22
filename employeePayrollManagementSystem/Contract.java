package employeePayrollManagementSystem;

public class Contract extends Employee{
	
	
	int hoursWorked;
	int hourlyRate;
	//int finalSalary;
	
	public Contract(int employeeID, String employeeName, String department,int hoursWorked,int hourlyRate) {
		super( employeeID,  employeeName,  department);
		
		this.hoursWorked=hoursWorked;
		this.hourlyRate=hourlyRate;
		
	}




	@Override
	public int finalSalary() {
		
		
		 finalSalary =  hoursWorked * hourlyRate;
		
		return finalSalary;
		
	}
	
	
	

}
