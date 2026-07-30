package amezon.tka.com;

public class Customer extends User {
	
	public Customer(int userId, String name) {
		
		super(userId, name);
		
	}
	public void shop() {
		
		System.out.println(name + " is Shopping...");
	}

}
