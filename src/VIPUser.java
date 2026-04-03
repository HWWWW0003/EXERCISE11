package src;
public class VIPUser extends RegisteredUsers {

    // 构造方法必须调用super()
    public VIPUser(String fullName, String emailAddress, String password) {
        super(fullName, emailAddress, password);
    }

    // 重写：VIP 20%折扣（*0.8）
    @Override
    public double calculateFare(double baseFare) {
        return baseFare * 0.8;
    }

    @Override
    public void displayUserType() {
        System.out.println("VIP User");
    }
}