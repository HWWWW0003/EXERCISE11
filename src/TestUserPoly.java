package src;

public class TestUserPoly {
    public static void main(String[] args) {
        // 直接使用类，删除多余的import src.RegularUser
        RegisteredUsers regular = new RegularUser("Alice", "alice@test.com", "123456");
        RegisteredUsers vip = new VIPUser("Bob", "bob@test.com", "654321");

        double baseFare = 3.0;
        System.out.println("=== User Type ===");
        regular.displayUserType();
        vip.displayUserType();

        System.out.println("\n=== Fare Calculation ===");
        System.out.println("Regular Fare: " + regular.calculateFare(baseFare));
        System.out.println("VIP Fare (20% off): " + vip.calculateFare(baseFare));
    }
}