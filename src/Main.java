package src;

public class Main {
    public static void main(String[] args) {
        // 初始化服务
        UserService userService = new UserService();
        RentalService rentalService = new RentalService();
        AdminPanel adminPanel = new AdminPanel(userService, rentalService);

        // 调用补全的方法，报错消失
        adminPanel.addNewUserMenu();
    }
}