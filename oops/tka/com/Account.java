package oops.tka.com;

public class Account {
	
	private String name ;
	private double balance;
	
	public Account(String name, double balance) {
		
		this.name=name;
		this.balance=balance;
		
		
	}
	
	public void deposit(double amount) {
		
		balance += amount;
		
		
	}
	
	public void show() {
		
		System.out.println(name);
		System.out.println(balance);
	}

}
