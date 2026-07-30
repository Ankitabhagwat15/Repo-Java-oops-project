package amezon.tka.com;

import java.util.ArrayList;

public class Card {
	
	ArrayList<Product> products = new ArrayList<>();
	
	public void addProduct(Product p) {
		
		products.add(p);
		
		System.out.println(p.getProductName() + "Added to Cart");
		
	}
	
	public void showCard() {
		
		double total = 0;
		
		System.out.println("\nCard Items");
		
		for(Product p : products) {
			
			System.out.println(p.getProductName()+" : "+p.getPrice());
			
			total += p.getPrice();
			
			
			
			
		}
		
		System.out.println("Total = "+total);
	}
	

}
