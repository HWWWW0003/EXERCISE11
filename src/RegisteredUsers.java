package src;
public class RegisteredUsers {
    private String fullName;
    private String emailAddress;
    private String password;

    // 父类构造方法
    public RegisteredUsers(String fullName, String emailAddress, String password) {
        this.fullName = fullName;
        this.emailAddress = emailAddress;
        this.password = password;
    }

    // 题目要求的两个方法
    public double calculateFare(double baseFare) {
        return baseFare;
    }

    public void displayUserType() {
        System.out.println("Regular User");
    }

    // Getter 方法（必须有）
    public String getFullName() {
        return fullName;
    }

    public String getEmailAddress() {
        return emailAddress;
    }

    public String getPassword() {
        return password;
    }
}