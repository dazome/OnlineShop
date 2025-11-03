package ui;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import model.Product;
import model.User;
import service.ProductManager;

public class PurchaseProductUI extends JFrame {
    public PurchaseProductUI(User user, ProductManager manager) {
        setTitle("خرید محصول");
        setSize(400, 300);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        DefaultListModel<String> listModel = new DefaultListModel<>();
        Product[] products = manager.getAllProducts();
        for (Product p : products) {
            if (p != null && p.isAvailable()) {
                listModel.addElement(p.getId() + " - " + p.getName() + " (" + p.getPrice() + " €)");
            }
        }

        JList<String> productList = new JList<>(listModel);
        JScrollPane scrollPane = new JScrollPane(productList);
        JButton buyButton = new JButton("خرید");
        JLabel resultLabel = new JLabel("", SwingConstants.CENTER);

        buyButton.addActionListener(e -> {
            String selected = productList.getSelectedValue();
            if (selected != null) {
                int selectedId = Integer.parseInt(selected.split(" ")[0]);
                for (Product p : products) {
                    if (p != null && p.getId() == selectedId) {
                        if (user.getBalance() >= p.getPrice()) {
                            user.buy(p);
                            resultLabel.setText("✅ خرید انجام شد!");
                        } else {
                            resultLabel.setText("❌ موجودی کافی نیست.");
                        }
                        return;
                    }
                }
            } else {
                resultLabel.setText("❗ محصولی را انتخاب کنید.");
            }
        });

        JPanel panel = new JPanel(new BorderLayout());
        panel.add(scrollPane, BorderLayout.CENTER);
        panel.add(buyButton, BorderLayout.SOUTH);
        panel.add(resultLabel, BorderLayout.NORTH);

        add(panel);
        setVisible(true);
    }
}