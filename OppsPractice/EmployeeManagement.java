package OppsPractice;

public class EmployeeManagement {
	
	public static void main(String[] args) {
		
		  
		  
		  
		  Department dpt1 = new Department(10,"IT");
		  Department dpt2 = new Department(20,"HR");
		  
		  
		  Employee employee1 = new Employee(1004,"JKL",800,dpt1); 
		  Employee employee2 = new Employee(1005,"MNO",900, dpt2);
		  
		  
		  employee1.changeDept(dpt2);
		
		  
			/*
			 * dpt1.displayDepartment(); dpt2.displayDepartment();
			 * 
			 */
		  
		  employee1.displayDetails();
		  System.out.println(employee1.sameDpt(employee2));
		  
		  
		  
			/*
			 * employee1.displayDetails();
			 * 
			 * employee2.displayDetails();
			 * 
			 * employee1.increaseSalary(200);
			 * 
			 * employee1.displayDetails();
			 * 
			 * employee2.increaseSalary(-100);
			 * 
			 * employee2.displayDetails();
			 * 
			 */
		  
		  
		  
		  
		  
		  
		  
		  
		  
		  /*
		 * employee1.employeeID= 1001; employee1.employeeName= "ABC"; employee1.salary=
		 * 500;
		 * 
		 * System.out.println(employee1.employeeID);
		 * System.out.println(employee1.employeeName);
		 * System.out.println(employee1.salary);
		 * 
		 * 
		 * employee2.employeeID= 1002; employee2.employeeName= "DEF"; employee2.salary=
		 * 600;
		 * 
		 * System.out.println(employee2.employeeID);
		 * System.out.println(employee2.employeeName);
		 * System.out.println(employee2.salary);
		 * 
		 * employee3.employeeID= 1003; employee3.employeeName= "GHI"; employee3.salary=
		 * 700;
		 * 
		 * System.out.println(employee3.employeeID);
		 * System.out.println(employee3.employeeName);
		 * System.out.println(employee3.salary);
		 */
	}


}
