package amezon.tka.com;

public class Product {

	private int productID;
	private String productName;
	private double price;
	
	public Product(int productId, String productName, double price) {
		
		this.productID= productId;
		this.productName= productName;
		this.price= price;
		
	}
	
	public String getProductName() {
		
		return productName;
		
		
	}
	
	public double getPrice() {
		
		return price;
		
		
	}
	public void displayProduct() {
		
		
		System.out.println(productID);
		System.out.println(productName);
		System.out.println(price);
		
	}
}
