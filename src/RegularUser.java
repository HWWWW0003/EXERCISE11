package src;
public class RegularUser extends RegisteredUsers {

    // 构造方法必须调用super()
    public RegularUser(String fullName, String emailAddress, String password) {
        super(fullName, emailAddress, password);
    }

    // 重写父类方法，必须加@Override
    @Override
    public double calculateFare(double baseFare) {
        return super.calculateFare(baseFare);
    }

    @Override
    public void displayUserType() {
        System.out.println("Regular User");
    }
}