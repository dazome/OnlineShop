package main;
import java.util.Scanner;
import model.*;
import service.ProductManager;
import auth.*;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        UserStore userStore = new UserStore();
        userStore.addUser(new User("admin", "admin123", 10_000, true));
        AuthService authService = new AuthService();

        ProductManager manager = new ProductManager(20);
        manager.addProduct(new Phone (1, "Galaxy S24", 800, "Samsung", "S24" , 5));
        manager.addProduct(new Laptop(2, "MacBook Air", 1200, "Apple"  , "M2" , 3));
        manager.addProduct(new Tablet(3, "iPad Pro"   , 1000, "Apple"  , "12.9", 2));

        boolean appRunning = true;
        while (appRunning) {
            User currentUser = null;

           
            while (currentUser == null) {
                System.out.println("\n🔐 1) ورود");
                System.out.println("📜 2) ثبت‌نام");
                System.out.println("🚪 3) خروج از برنامه");
                System.out.print("انتخاب: ");
                int choice = scanner.nextInt();
                scanner.nextLine();

                switch (choice) {
                    case 1 -> {
                        System.out.print("نام کاربری: ");
                        String u = scanner.nextLine();
                        System.out.print("رمز عبور: ");
                        String p = scanner.nextLine();
                        currentUser = authService.login(u, p);
                    }
                    case 2 -> {
                        System.out.print("نام کاربری جدید: ");
                        String u = scanner.nextLine();
                        System.out.print("رمز عبور: ");
                        String p = scanner.nextLine();
                        System.out.print("موجودی اولیه: ");
                        double bal = scanner.nextDouble();
                        scanner.nextLine();
                        if (bal < 0) {
                            System.out.println("موجودی نمی‌تواند منفی باشد!");
                            continue;
                        }
                        currentUser = authService.signup(u, p, bal, false);
                        if (currentUser != null) {
                            System.out.println("✅ ثبت‌نام موفق بود!");
                        }
                    }
                    case 3 -> {
                        System.out.println("خروج از برنامه...");
                        appRunning = false;
                    }
                    default -> System.out.println("گزینه نامعتبر!");
                }

                if (!appRunning) break;
            }

            if (!appRunning) break;

            
            boolean userLoggedIn = true;
            while (userLoggedIn) {
                System.out.println("\n======== منو ========");
                System.out.println("1) مشاهدهٔ محصولات");
                System.out.println("2) خرید محصول");
                if (currentUser.isAdmin()) {
                    System.out.println("3) افزودن محصول جدید (مدیر)");
                }
                System.out.println("0) خروج (بازگشت به منوی اصلی)");
                System.out.print("انتخاب: ");
                int option = scanner.nextInt();
                scanner.nextLine();

                switch (option) {
                    case 1 -> manager.checkProducts();

                    case 2 -> {
                        System.out.print("شناسهٔ محصول را وارد کنید: ");
                        int id = scanner.nextInt();
                        scanner.nextLine();
                        Product selected = null;
                        for (Product p : manager.getAllProducts()) {
                            if (p != null && p.getId() == id) {
                                selected = p;
                                break;
                            }
                        }
                        if (selected != null) {
                            currentUser.buy(selected);
                        } else {
                            System.out.println("❌ محصول پیدا نشد.");
                        }
                    }

                    case 3 -> {
                        if (!currentUser.isAdmin()) {
                            System.out.println("⛔ دسترسی غیرمجاز!");
                            break;
                        }
                        System.out.print("🔧 نوع محصول (phone/laptop/tablet): ");
                        String type = scanner.nextLine().trim().toLowerCase();
                        System.out.print("شناسه: ");
                        int pid = scanner.nextInt(); scanner.nextLine();
                        System.out.print("نام: ");
                        String name = scanner.nextLine();
                        System.out.print("قیمت: ");
                        double price = scanner.nextDouble(); scanner.nextLine();
                        System.out.print("برند: ");
                        String brand = scanner.nextLine();
                        System.out.print("مدل: ");
                        String model = scanner.nextLine();
                        System.out.print("تعداد موجودی: ");
                        int qty = scanner.nextInt(); scanner.nextLine();

                        Product np = switch (type) {
                            case "phone"  -> new Phone (pid, name, price, brand, model, qty);
                            case "laptop" -> new Laptop(pid, name, price, brand, model, qty);
                            case "tablet" -> new Tablet(pid, name, price, brand, model, qty);
                            default       -> null;
                        };

                        if (np != null) {
                            manager.addProduct(np);
                            System.out.println("✅ محصول اضافه شد.");
                        } else {
                            System.out.println("❌ نوع نامعتبر.");
                        }
                    }

                    case 0 -> {
                        System.out.println("🔙 خروج از حساب کاربری...");
                        userLoggedIn = false;
                    }

                    default -> System.out.println("گزینه نامعتبر!");
                }
            }
        }
        scanner.close();
    }
}
