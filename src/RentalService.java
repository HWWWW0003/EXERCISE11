package src;
public class RentalService {
    // 题目要求：基础费用常量
    public static final double BASE_FARE = 3.0;

    // 模拟输入，接收用户对象
    public void simulateApplicationInput(RegisteredUsers user) {
        System.out.println("\n=== 租车服务 ===");
        System.out.println("用户：" + user.getFullName());
        user.displayUserType();
    }

    // 结束行程，计算费用（多态调用）
    public void removeTrip(RegisteredUsers user) {
        System.out.println("\n=== 行程结束 ===");
        double finalFare = user.calculateFare(BASE_FARE);
        System.out.println("基础费用：" + BASE_FARE);
        System.out.println("最终费用：" + finalFare);
    }
}