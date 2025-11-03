package auth;

import model.User;
import service.UserDAO;

public class AuthService {
    private final UserDAO userDAO = new UserDAO();
    private User loggedInUser;
    
    public AuthService() {}
    
    public User signup(String username, String password, double balance, boolean isAdmin) {
        username = username.trim();                         // ← ❶

        if (userDAO.findByUsername(username) != null) {
            System.out.println("❌ کاربر از قبل وجود دارد.");
            return null;
        }

        User newUser = new User(username, password, balance, isAdmin);
        if (userDAO.addUser(newUser)) {
            System.out.println("✅ ثبت‌نام موفقیت‌آمیز بود.");
            return newUser;
        } else {
           
            System.out.println("❌ خطا در ثبت‌نام (دوباره امتحان کنید).");
            return null;
        }
    }

    public User login(String username, String password) {
        User user = userDAO.findByUsername(username);
        if (user != null && user.checkPassword(password)) {
            loggedInUser = user;
            System.out.println("✅ ورود موفقیت‌آمیز بود.");
            return user;
        } else {
            System.out.println("❌ نام کاربری یا رمز اشتباه است.");
            return null;
        }
    }

    public User getLoggedInUser() {
        return loggedInUser;
    }
    
    
}