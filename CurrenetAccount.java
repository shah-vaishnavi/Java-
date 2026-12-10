package oop.bank;

public class CurrenetAccount extends BankAccount {

	private double maxCredit; 
	public CurrenetAccount(String name) {
		super(name);
		maxCredit = 5000;
		System.out.println("CurrenetAccount(string) constructor invoked ");
	}

	public CurrenetAccount(String name, double balance) {
		this(name);
		//this.balance = balance;
		super.balance = balance;
		System.out.println("CurrenetAccount(string, double) constructor invoked ");
	}

	public double getMaxCredit() {
		return maxCredit;
	}

	public void setMaxCredit(double maxCredit) {
		this.maxCredit = maxCredit;
	}

	@Override
	public void withdraw(double amount) {
		if(amount > balance+maxCredit) {
			System.out.println("amount shold not be grater than "+(balance+maxCredit));
			return;
		}
		//super.withdraw(amount);
	}
	
	

}
