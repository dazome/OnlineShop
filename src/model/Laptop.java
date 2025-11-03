package model;

public class Laptop extends Product {
	private String brand;
	private String model;
	private int quantity;
	
	public Laptop(int id,String name,double price, String brand, String model, int quantity) {
		this.id=id;
		this.name=name;
		this.price=price;
		this.brand=brand;
		this.model=model;
		this.quantity=quantity;
		
		stock += quantity;
	}
	@Override
	public boolean isAvailable() {
		return quantity > 0;
	}
	
	@Override
	public void order() {
		if(isAvailable()) {
			quantity--;
			stock--;
			   System.out.println("Laptop ordered: " + name + " - " + model);
        } else {
            System.out.println("Out of stock for this Laptop.");
       
		
		}
	}
	
	@Override
	public void deliver() {
		 System.out.println("Delivering laptop: " + name + " - " + model);
	}
	
	@Override
	public String toString() {
	    return "💻 Laptop - " + name + " (" + brand + " " + model + ") - $" + price + " | موجودی: " + quantity;
	}
	
	@Override
	public int getQuantity() {
	    return this.quantity;
	}
}
