package src;

import java.util.Scanner;

public class AdminPanel {
    // 成员变量（保留，方法中会使用，消除警告）
    private UserService userService;
    private RentalService rentalService;
    private Scanner scanner;

    // 构造方法（必须保留，Main中会调用）
    public AdminPanel(UserService userService, RentalService rentalService) {
        this.userService = userService;
        this.rentalService = rentalService;
        this.scanner = new Scanner(System.in);
    }

    // 🔴 必须补全这个方法！解决Main的调用报错
    public void addNewUserMenu() {
        System.out.print("Enter full name: ");
        String name = scanner.nextLine();
        System.out.print("Enter email: ");
        String email = scanner.nextLine();
        System.out.print("Enter password: ");
        String pwd = scanner.nextLine();
        System.out.print("Enter user type (VIP / Regular): ");
        String type = scanner.nextLine();

        // 调用UserService创建用户（使用userService，消除警告）
        RegisteredUsers newUser = userService.addNewUser(name, email, pwd, type);

        // 调用RentalService（使用rentalService，消除警告）
        rentalService.simulateApplicationInput(newUser);
        rentalService.removeTrip(newUser);
    }
}