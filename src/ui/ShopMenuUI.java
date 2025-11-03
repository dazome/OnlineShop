package ui;

import javax.swing.*;
import java.awt.*;

import model.Laptop;
import model.Phone;
import model.Product;
import model.Tablet;
import model.User;
import service.ProductManager;
import ui.ProductTableUI;
public class ShopMenuUI {
    private User user;
    private ProductManager productManager;

    public ShopMenuUI(User user) {
        this.user = user;
        this.productManager=new ProductManager(100);
        
        productManager.addProduct(new Phone(1, "Galaxy S24", 800, "Samsung", "S24" , 5));
    	productManager.addProduct(new Laptop(2, "MacBook Air", 1200, "Apple"  , "M2" , 3));
    	productManager.addProduct(new Tablet(3, "iPad Pro"   , 1000, "Apple"  , "12.9", 2));
    	
        showMenu();  
    }

    private void showMenu() {
    	
    	
    	
        JFrame frame = new JFrame("منوی فروشگاه");
        frame.setSize(400, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        String welcome = user.isAdmin() 
            ?  user.getUsername() + " :ادمین عزیز خوش آمدید "  
            : user.getUsername() + " :کاربر عزیز خوش آمدید "  ;
        JLabel label = new JLabel(welcome, SwingConstants.CENTER);

        String[] options = user.isAdmin()
            ? new String[]{"مشاهدهٔ محصولات", "خرید محصول", "افزودن محصول جدید", "خروج"}
            : new String[]{"مشاهدهٔ محصولات", "خرید محصول", "خروج"};

        JList<String> list = new JList<>(options);
        JScrollPane scrollPane = new JScrollPane(list);
        JButton selectBtn = new JButton("تایید");

        selectBtn.addActionListener(e -> {
            int choice = list.getSelectedIndex();
            switch (choice) {
                case 0 ->  {
                   ProductTableUI.showProducts(productManager.getAllProducts());
                    }
                  
               
                case 1 -> new PurchaseProductUI(user,productManager);
                case 2 -> {
                    if (user.isAdmin()) {
                        new AddProductUI(productManager);
                    } else {
                        frame.dispose();
                        new SimpleAuthUI();
                    }
                }
                case 3 -> {
                    if (user.isAdmin()) { frame.dispose(); new SimpleAuthUI();}
                }
                default -> JOptionPane.showMessageDialog(frame, "لطفاً گزینه‌ای را انتخاب کنید.");
            }
        });

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.add(label);
        panel.add(scrollPane);
        panel.add(selectBtn);

        frame.setContentPane(panel);
        frame.setVisible(true);
    }
}