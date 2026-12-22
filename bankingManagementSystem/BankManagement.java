package bankingManagementSystem;

import java.util.ArrayList;

public class BankManagement {
	
	/*
	 * A bank wants to develop a simple application to manage customers and their
	 * bank accounts.
	 * 
	 * The application should allow the bank to:
	 * 
	 * Register customers. Create bank accounts. Deposit and withdraw money. Check
	 * account balances. Associate accounts with customers. Transfer money between
	 * accounts
	 */

	public static void main(String[] args) {
		
		ArrayList<Account> list = new ArrayList<>();
		
		Customer customer1 = new Customer(101,"John","john@gmail.com");
		Customer customer2= new Customer(102,"Sarah","sarah@gmail.com");
		Customer customer3 = new Customer(103,"Mike","mike@gmail.com");
		
		Account account1 = new Account(1001,"John",5000,customer1);
		Account account2 = new Account(1002,"Sarah",8000,customer2);
		Account account3 = new Account(1003,"Mike",3000,customer3);
		
		
		
		account1.depositMoney(1000);
		
		account1.withdrawMoney(1000);
		account1.transferMoney(account3, 1000);
		
		
		  list.add(account1); list.add(account2); list.add(account3); int sum=0;
		  for(Account a : list) {
		  
		  a.displayAccountDetails(); sum=sum+a.balance;
		  
		  
		  } System.out.println(sum);
		 
		 
	}

}
