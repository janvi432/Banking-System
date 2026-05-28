package BankingSystem;

public class Account extends Customer {
	private int accountNumber;
	private int balance;
	
	public Account(String fName, String lName, int accNum, int bal) {
		setFirstName(fName);
		setLastName(lName);
		accountNumber = accNum;
		balance = bal;
	}
    
	public int getAccountNumber() {
		return accountNumber;
	}
	
	public int getBalance() {
		return balance;
	}
	
	public void deposit(int amount) {
		balance += amount;
	}
	
	public void withdraw(int amount) {
		balance -= amount;
	}
} 


