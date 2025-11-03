package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;

import model.Product;

public class ProductTableUI {

    public static void showProducts(Product[] products) {
        // تعریف جدول
        String[] columnNames = {"نوع", "نام", "قیمت", "موجودی"};
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0);

        for (Product p : products) {
            if (p == null) continue; 
            String type = p.getClass().getSimpleName();
            String name = p.name;
            double price = p.price;
            String stock = p.isAvailable() ? "✅" : "❌";
            Object[] rowData = {type, name, price, stock};
            tableModel.addRow(rowData);
        }

        JTable table = new JTable(tableModel);
        JScrollPane scrollPane = new JScrollPane(table);

        JFrame frame = new JFrame("لیست محصولات");
        frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        frame.setSize(500, 300);
        frame.add(scrollPane);
        frame.setVisible(true);
    }
}