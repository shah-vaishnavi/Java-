package oop;

public class BankAccount {
	private int accountNumber;
	private String name;
	protected double balance;
	
	public BankAccount(int accountNumber, String name) {
		this.accountNumber = accountNumber;
		this.name = name;
		System.out.println("constructor BankAccount(int, String) invoked");
	}
	
	public BankAccount(int accountNumber, String name, double bal) {
		this(accountNumber,name);
		System.out.println("constructor BankAccount(int, String,double) invoked");
		balance = bal;
		
	}
		
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAccountNumber() {
		return accountNumber;
	}

	public double getBalance() {
		return balance;
	}

	public void setBalance(double balance) {
		this.balance = balance;
	}

	public void deposite(double amount) {
		if(amount<0) {
			System.out.println("Invalid amount ("+amount+"), should not be negative");
			return;
		}
		balance += amount;
	}
	
	public void withdraw(double amount) {
		if(amount<0) {
			System.out.println("Invalid amount ("+amount+"), should not be negative");
			return;
		}else if(amount>balance) {
			System.out.println("Invalid amount ("+amount+"), should not grater than balance");
			return;
		}
		balance -= amount;
	}

	public void displyAccontDetails() {
		System.out.println("Acc No: "+accountNumber);
		System.out.println("Name: "+name);
		System.out.println("balance: "+balance);
	}	
}
