package service;

import java.sql.Connection;
import java.sql.SQLException;

public class TestConnection {
    public static void main(String[] args) {
        try (Connection conn = DatabaseConnector.connect()) {
            if (conn != null) {
                System.out.println("اتصال به دیتابیس موفقیت‌آمیز بود ");
            } else {
                System.out.println("اتصال برقرار نشد ");
            }
        } catch (SQLException e) {
            System.out.println("خطا در اتصال به دیتابیس:");
            e.printStackTrace();
        }
    }
}