package bankingManagementSystem;

public class Customer {

	
	
	    int customerId;
	    String customerName;
	    String email;
	    
	    
	   public Customer(int customerId,String customerName, String email) { 
	    
	    
	    this.customerId=customerId;
	    this.customerName=customerName;
	    this.email=email;
	    
	   }  
	   
	   public void displayCustomer() {
		   
		   
		   	System.out.println(customerId);
		   	System.out.println(customerName);
		   	System.out.println(email);	  
		   	
	   
	   }
	   
	   public void isSameCusotmer(Customer custom) {
			
			if(this.customerId==custom.customerId) {
				System.out.println("Same cutomer");
				return;
				
			}else {
				
				System.out.println("Different");
			}
}
}