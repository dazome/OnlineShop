package service;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseConnector {
	private static final String URL = "jdbc:sqlserver://DESKTOP-376SJ0I:1433;databaseName=OnlineShopDB;encrypt=true;trustServerCertificate=true;integratedSecurity=true;";

    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }
}