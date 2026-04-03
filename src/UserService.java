package src;

import java.util.ArrayList;
import java.util.List;

public class UserService {
    private List<RegisteredUsers> registeredUsersList;

    public UserService() {
        registeredUsersList = new ArrayList<>();
    }

    public RegisteredUsers addNewUser(String fullName, String emailAddress, String password, String userType) {
        RegisteredUsers newUser;
        if (userType.equalsIgnoreCase("VIP")) {
            newUser = new VIPUser(fullName, emailAddress, password);
        } else {
            newUser = new RegularUser(fullName, emailAddress, password);
        }
        registeredUsersList.add(newUser);
        return newUser;
    }

    public List<RegisteredUsers> getRegisteredUsersList() {
        return registeredUsersList;
    }
}