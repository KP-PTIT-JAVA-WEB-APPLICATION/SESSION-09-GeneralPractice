package com.ptit.generalpractice.repository;

import com.ptit.generalpractice.entity.User;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class UserRepository {
    private List<User> users;

    public UserRepository() {
        this.users = new ArrayList<>();
        users.add(new User("kien", "kien123"));
        users.add(new User("dinh", "dinh123"));
        users.add(new User("loc", "loc123"));
    }

    public boolean login(String username, String password) {
        return users.stream().anyMatch(u -> u.getUsername().equals(username) && u.getPassword().equals(password));
    }
}
