package oop.bank;

abstract public class BankAccount {
	private int accountNumber;
	private String name;
	protected double balance;
	private 
	static int accSeed = 1000;
	public BankAccount(String name) {		
		this.accountNumber = generateNextAccNumber();
		this.name = name;
		System.out.println("constructor BankAccount(int, String) invoked");
	}
	private static int generateNextAccNumber() {
		accSeed = accSeed + 1;
		return accSeed;
	}
	
	public BankAccount(String name, double bal) {
		this(name);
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
