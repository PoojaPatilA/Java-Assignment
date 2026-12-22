package employeePayrollManagementSystem;

import java.util.ArrayList;

public class PayrollProcessing {

	public static void main(String[] args) {
		int total=0;
		ArrayList<Employee> list = new ArrayList<>();
		
		Permanent permanent1 = new Permanent (101,"John","IT",5000,1000);
		
		Contract contract = new Contract(102,"Sarah","HR",160,30);
		
		Intern intern = new Intern(103,"Mike","Finance",1500);
		
		Permanent permanent2 = new Permanent (104, "Emma","IT", 6000, 1500);
		
		list.add(permanent1);
		list.add(contract);
		list.add(intern);
		list.add(permanent2);
		
		for(Employee emp:list) {
			
			emp.displayDetails();
			
			 total=total+emp.finalSalary;
			 System.out.println("Total Salary- " + total);
		}
		
		
		
	}

}
