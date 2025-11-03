package model;

public abstract class Product implements Deliverable{
	public int id;
	public String name;
	public double price;
	
	public int getId() {
	    return id;
	}

	public String getName() {
	    return name;
	}

	public double getPrice() {
	    return price;
	}
	
	protected static int stock=0;
	public int getStock() {
	    return stock;
	}
	
	public abstract boolean isAvailable();
	public abstract void order();
	
	public abstract int getQuantity();

}
