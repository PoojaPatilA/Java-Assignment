package bankingManagementSystem;

public class Account {
	int accountNumber; 
	String customerName;
	int balance;
	Customer associatedCustomer;
	

	public Account(int accountNumber,String customerName, int balance, Customer associatedCustomer)
	{
		this.accountNumber=accountNumber;
		this.balance=balance;
		this.associatedCustomer=associatedCustomer;
		this.customerName=customerName;
		
	}


	public void displayAccountDetails() {
		
		System.out.println(accountNumber);
		System.out.println(customerName);
		System.out.println(balance);
		associatedCustomer.displayCustomer();
		
	}
	
	
	public int depositMoney(int deposite) {
		
		
		if(deposite<=0) {
			
			System.out.println("Please enter valid amount");
			
			return balance;
		}else
			
			
			
		 balance= deposite+ balance;
		System.out.println(balance);
		return balance;
		
		
	}
	
	public int withdrawMoney(int withdrawAmount) {
		if(withdrawAmount<=0) {
			System.out.println("Please enter valid amount");
			
			return balance;
			
		}else
			if(withdrawAmount>balance) {
				System.out.println("insufficient Balance");
				return balance;
			}
			
		balance = balance-withdrawAmount;
		System.out.println(balance);
		return balance;
		
	}
	
	public void transferMoney(Account acc, int transferAmount )
	
	{
	 if(transferAmount<=0) {
		 
		 System.out.println("Invalid amount");
		 return;
	 }else if (transferAmount>balance) {
		 
		 System.out.println("Insufficint balance");
		 return;
	 }else if(acc==null) {
		 
		 System.out.println("Please Enter Receiver Details");
		 return;
		 
	 }else if(this==acc) {
		 
		 System.out.println("Sender and receiver are same");
		 return;
	 }
	 
		balance =balance- transferAmount;
		
	acc.balance=acc.balance+transferAmount;
	
	
	}
		
			
			
			
		
		
	
}
