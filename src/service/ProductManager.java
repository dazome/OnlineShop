package service;
import model.Product;

public class ProductManager {

	private Product[] products;
	private int count;
	
	public ProductManager(int capacity) {
		products= new Product[capacity];
		count=0;
	}
	public void addProduct(Product product) {
		if(count< products.length) {
			products[count++]=product;
			System.out.println("product added");
		}else {
			System.out.println("No space to add more products");
			
		}
		
	}
	
	public void checkProducts() {
		System.out.println("Available Products:");
		for (int i=0; i<count;i++) {
			if(products[i].isAvailable()) {
				System.out.println(products[i].id + ") " + products[i].getClass().getSimpleName() + ": " + products[i].name + " - " + products[i].price);
			
		}}
		}
	public Product[] getAllProducts() {
	    Product[] result = new Product[count];
	    for (int i = 0; i < count; i++) {
	        result[i] = products[i];
	    }
	    return result;
	}
}