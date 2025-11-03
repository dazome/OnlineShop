package service;

import model.Product;
import java.sql.*;

public class ProductDAO {
    public boolean updateProductQuantity(Product product) {
        String sql = "UPDATE Products SET quantity = ? WHERE name = ?";
        try (Connection conn = DatabaseConnector.connect();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, product.getQuantity());
            stmt.setString(2, product.getName());
            stmt.executeUpdate();
            return true;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
}