package service;

import model.User;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {
	public boolean addUser(User user) {
	    String sql = "INSERT INTO dbo.Users(username, password, balance, isAdmin) VALUES(?, ?, ?, ?)";
	    try (Connection conn = DatabaseConnector.connect();
	         PreparedStatement stmt = conn.prepareStatement(sql)) {

	        stmt.setString (1, user.getUsername().trim());   
	        stmt.setString (2, user.getPassword());
	        stmt.setDouble (3, user.getBalance());
	        stmt.setBoolean(4, user.isAdmin());

	        stmt.executeUpdate();
	        return true;

	    } catch (SQLException ex) {
	        
	        if (ex.getErrorCode() == 2627) {
	            System.err.println("username تکراری است");
	        } else {
	            ex.printStackTrace();
	        }
	        return false;
	    }
	}
    
    public static User getUserByUsernameAndPassword(String username, String password) {
        try (Connection conn = DatabaseConnector.connect()) {
            String query = "SELECT * FROM Users WHERE username = ? AND password = ?";
            PreparedStatement stmt = conn.prepareStatement(query);
            stmt.setString(1, username);
            stmt.setString(2, password);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String uname = rs.getString("username");
                String pass = rs.getString("password");
                double balance = rs.getDouble("balance");
                boolean isAdmin = rs.getBoolean("isAdmin");
                return new User(uname, pass, balance, isAdmin);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    
    public User findByUsername(String username) {
        try (Connection conn = DatabaseConnector.connect()) {
            String sql = "SELECT username, password, balance, isAdmin " +
                         "FROM dbo.Users WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username.trim());      
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                String password = rs.getString(2);
                double balance  = rs.getDouble(3);
                boolean isAdmin = rs.getBoolean(4);
                return new User(username.trim(), password, balance, isAdmin);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }
    
    public static void updateUserBalance(User user) {
        try (Connection conn = DatabaseConnector.connect()) {
            String sql = "UPDATE Users SET balance = ? WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setDouble(1, user.getBalance());
            stmt.setString(2, user.getUsername());
            stmt.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
}