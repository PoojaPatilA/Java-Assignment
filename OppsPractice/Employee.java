package OppsPractice;

public class Employee {

	int employeeID;
	String employeeName;
	private int salary;
	Department department;
	public Employee(int employeeID, String employeeName, int salary, Department department) {

		this.employeeID = employeeID;
		this.employeeName = employeeName;
		this.salary = salary;
		this.department =department;
	}

	public void displayDetails() {

		System.out.println(employeeID);
		System.out.println(employeeName);
		System.out.println(salary);
		
		department.displayDepartment();
		
	}
	
	
	public void setSalary(int salary) {
		
		if(salary>=0) {
			this.salary=salary;
		}else {
			
			System.out.println("Invalid salary");
		}
		
		
	}
	
	public int  getSalary() {
		
		this.salary= salary;
		return salary;
	}
	
	public int increaseSalary(int increment){
		
		if(increment<0) {
			
			System.out.println("Invalid");
			
			return salary;
			
			
		}
		
		salary = increment + salary;
		
		return salary;
	}
	
		
	
	public void changeDept(Department department) {
		
		this.department=department;
		
	}
	
	
	public boolean sameDpt(Employee emp) {
		
		    return  this.department.equals(emp.department);
		      
	
		}
		
		
	}
	
	


