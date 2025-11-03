package model;

import service.ProductDAO;
import service.UserDAO;

public class User {
private String username;
private String password;
private double balance;
private boolean isAdmin;

public User(String username, String password, double balance,boolean isAdmin) {
	this.username=username;
	   this.password = password;
       this.balance = balance;
       this.isAdmin = isAdmin;
}
public boolean buy(Product product) {
    if (product.isAvailable() && balance >= product.price) {
        product.order();
        balance -= product.price;

        ProductDAO productDAO = new ProductDAO();
        boolean updatedProduct = productDAO.updateProductQuantity(product);

        UserDAO.updateUserBalance(this);  

        if (updatedProduct) {
            System.out.println("✅ Purchase successful! Remaining balance: " + balance);
            return true;
        } else {
            System.out.println("❌ Purchase failed: Database error.");
        }
    } else {
        System.out.println("❌ Purchase failed: Not enough balance or product unavailable.");
    }

    return false;
}

public boolean isAdmin() {
    return isAdmin;
}

public double getBalance() {
    return balance;
}

public String getUsername() {
    return username;
}

public boolean checkPassword(String inputPassword) {
    return this.password.equals(inputPassword);
}
public String getPassword() {
	
	return password;
}
}
