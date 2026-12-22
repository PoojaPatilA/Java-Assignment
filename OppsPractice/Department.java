package OppsPractice;

public class Department {
	
	
	
	int departmentID;
	String departmentName;
	
	
	public Department(int departmentID,String departmentName ){
		
		this.departmentID=departmentID;
		this.departmentName=departmentName;
	}
	
	public void displayDepartment() {
		
		System.out.println(departmentID);
		System.out.println(departmentName);
		
	}
	
	
}
