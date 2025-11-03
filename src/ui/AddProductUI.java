package ui;

import javax.swing.*;
import java.awt.*;
import model.*;
import service.ProductManager;

public class AddProductUI {
    public AddProductUI(ProductManager productManager) {
        JFrame frame = new JFrame("افزودن محصول جدید");
        frame.setSize(400, 400);
        frame.setLocationRelativeTo(null);

        JPanel panel = new JPanel(new GridLayout(8, 2, 5, 5));

        JTextField idField = new JTextField();
        JTextField nameField = new JTextField();
        JTextField priceField = new JTextField();
        JTextField brandField = new JTextField();
        JTextField modelField = new JTextField();
        JTextField quantityField = new JTextField();
        String[] types = {"phone", "laptop", "tablet"};
        JComboBox<String> typeBox = new JComboBox<>(types);

        JButton addBtn = new JButton("افزودن");

        panel.add(new JLabel(":نوع محصول"));
        panel.add(typeBox);
        panel.add(new JLabel(":شناسه"));
        panel.add(idField);
        panel.add(new JLabel(":نام"));
        panel.add(nameField);
        panel.add(new JLabel(":قیمت"));
        panel.add(priceField);
        panel.add(new JLabel(":برند"));
        panel.add(brandField);
        panel.add(new JLabel(":مدل"));
        panel.add(modelField);
        panel.add(new JLabel(":تعداد موجودی"));
        panel.add(quantityField);
        panel.add(addBtn);

        frame.add(panel);
        frame.setVisible(true);

        addBtn.addActionListener(e -> {
            try {
                String type = (String) typeBox.getSelectedItem();
                int id = Integer.parseInt(idField.getText());
                String name = nameField.getText();
                double price = Double.parseDouble(priceField.getText());
                String brand = brandField.getText();
                String model = modelField.getText();
                int qty = Integer.parseInt(quantityField.getText());

                Product newProduct = switch (type) {
                    case "phone"  -> new Phone(id, name, price, brand, model, qty);
                    case "laptop" -> new Laptop(id, name, price, brand, model, qty);
                    case "tablet" -> new Tablet(id, name, price, brand, model, qty);
                    default       -> null;
                };

                if (newProduct != null) {
                    productManager.addProduct(newProduct);
                    JOptionPane.showMessageDialog(frame, "✅ محصول با موفقیت افزوده شد.");
                    frame.dispose();
                } else {
                    JOptionPane.showMessageDialog(frame, "❌ نوع نامعتبر.");
                }

            } catch (Exception ex) {
                JOptionPane.showMessageDialog(frame, "❌ لطفاً مقادیر معتبر وارد کنید.");
            }
        });
    }
}
