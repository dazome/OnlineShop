package ui;

import javax.swing.*;
import java.awt.*;
import model.User;
import auth.UserStore;
import auth.AuthService;

public class SimpleAuthUI {

    private static AuthService authService = new AuthService();

    public SimpleAuthUI() {
        buildUI();
    }

    public static void main(String[] args) {
      

        new SimpleAuthUI();
    }

    private void buildUI() {
        JFrame frame = new JFrame("فروشگاه آنلاین - ورود و ثبت‌نام");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 300);

        JTabbedPane tabs = new JTabbedPane();

        
        JPanel loginPanel = new JPanel(new GridLayout(4, 1));
        JTextField loginUser = new JTextField();
        JPasswordField loginPass = new JPasswordField();
        JButton loginBtn = new JButton("ورود");
        JLabel loginMsg = new JLabel("", SwingConstants.CENTER);

        loginPanel.add(new JLabel(":نام کاربری"));
        loginPanel.add(loginUser);
        loginPanel.add(new JLabel(":رمز عبور"));
        loginPanel.add(loginPass);
        loginPanel.add(loginBtn);
        loginPanel.add(loginMsg);

        loginBtn.addActionListener(e -> {
            String u = loginUser.getText().trim();
            String p = new String(loginPass.getPassword());
            User user = authService.login(u, p);
            if (user != null) {
                loginMsg.setText("✅ ورود موفق!");
                frame.dispose(); 
                new ShopMenuUI(user); 
            } else {
                loginMsg.setText("❌ نام کاربری یا رمز عبور اشتباه است.");
            }
        });

        
        JPanel signupPanel = new JPanel(new GridLayout(5, 1));
        JTextField signupUser = new JTextField();
        JPasswordField signupPass = new JPasswordField();
        JTextField signupBalance = new JTextField();
        JButton signupBtn = new JButton("ثبت‌نام");
        JLabel signupMsg = new JLabel("", SwingConstants.CENTER);

        signupPanel.add(new JLabel(":نام کاربری جدید"));
        signupPanel.add(signupUser);
        signupPanel.add(new JLabel(":رمز عبور"));
        signupPanel.add(signupPass);
        signupPanel.add(new JLabel(":موجودی اولیه"));
        signupPanel.add(signupBalance);
        signupPanel.add(signupBtn);
        signupPanel.add(signupMsg);

        signupBtn.addActionListener(e -> {
            try {
                String u = signupUser.getText().trim();
                String p = new String(signupPass.getPassword());
                double bal = Double.parseDouble(signupBalance.getText());

                User user = authService.signup(u, p, bal, false);
                if (user != null) {
                    signupMsg.setText("✅ ثبت‌نام موفق بود!");
                    frame.dispose(); 
                    new ShopMenuUI(user); 
                } else {
                    signupMsg.setText("❌ این نام کاربری قبلاً استفاده شده.");
                }
            } catch (Exception ex) {
                signupMsg.setText("❌ موجودی معتبر وارد کنید.");
            }
        });

        tabs.addTab("ورود", loginPanel);
        tabs.addTab("ثبت‌نام", signupPanel);

        frame.add(tabs);
        frame.setVisible(true);
    }
}