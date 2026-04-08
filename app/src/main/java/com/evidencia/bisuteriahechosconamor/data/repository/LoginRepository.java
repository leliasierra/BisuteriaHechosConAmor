package com.evidencia.bisuteriahechosconamor.data.repository;

import com.evidencia.bisuteriahechosconamor.data.model.User;
import java.util.ArrayList;
import java.util.List;

public class LoginRepository {
    private static LoginRepository instance;
    private final List<User> registeredUsers = new ArrayList<>();

    private LoginRepository() {
        // Mock user
        registeredUsers.add(new User("Admin User", "admin@bisuteria.com", "123456789", "admin", "1234"));
    }

    public static synchronized LoginRepository getInstance() {
        if (instance == null) {
            instance = new LoginRepository();
        }
        return instance;
    }

    public boolean authenticate(String username, String password) {
        for (User user : registeredUsers) {
            if (user.getUsername().equalsIgnoreCase(username) && user.getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    public void registerUser(User user) {
        registeredUsers.add(user);
    }

    public boolean isUsernameTaken(String username) {
        for (User user : registeredUsers) {
            if (user.getUsername().equalsIgnoreCase(username)) {
                return true;
            }
        }
        return false;
    }
}
