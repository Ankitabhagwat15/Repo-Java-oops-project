package amezon.tka.com;

public class User {
	
	protected int userID;
	
	protected String name;
	
	public User(int userID, String name) {
		
		this.userID = userID;
		
		this.name = name;
		
		
	}
	public void displayUser() {
		
		System.out.println("user ID : "+ userID);
		System.out.println("Name : "+ name);
	}

}
