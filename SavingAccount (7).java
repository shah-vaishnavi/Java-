package oop;


//child class 					   parent class	
public class SavingAccount extends BankAccount{

	public SavingAccount(int accountNumber, String name, double bal) {
		//super();
		super(accountNumber, name);
		System.out.println("constructor SavingAccount(int, String, double) ececuted");
		balance = bal;
	}

	public SavingAccount(int accountNumber, String name) {
		super(accountNumber, name);
		System.out.println("constructor SavingAccount(int, String) ececuted");
		
	}

	
	
}
