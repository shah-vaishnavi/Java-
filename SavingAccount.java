package oop.bank;


//child class 					   parent class	
public class SavingAccount extends BankAccount{
	static protected double minBalance=100;
	protected static double interestRate= 2.5;
	public SavingAccount(String name, double bal) {
		//super();
		super(name);
		System.out.println("constructor SavingAccount(int, String, double) ececuted");
		balance = bal;
	}

	public SavingAccount(String name) {
		super(name);
		System.out.println("constructor SavingAccount(int, String) ececuted");
		
	}

	public static double getMinBalance() {
		return minBalance;
	}

	public static void setMinBalance(double minBalance) {
		SavingAccount.minBalance = minBalance;
	}

	public static double getInterestRate() {
		return interestRate;
	}

	public static void setInterestRate(double interestRate) {
		SavingAccount.interestRate = interestRate;
	}

	@Override
	public void withdraw(double amount) {
		if(balance-amount < minBalance) {
			System.out.println("amount should be <= "+(balance-minBalance));
			return;
		}
		if(amount<0) {
			System.out.println("Invalid amount ("+amount+"), should not be negative");
			return;
		}else if(amount>balance) {
			System.out.println("Invalid amount ("+amount+"), should not grater than balance");
			return;
		}
		balance -= amount;
		//super.withdraw(amount);
	}

	
	
}
