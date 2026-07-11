package com.gourav.service;

import com.gourav.model.User;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class UserService {
    private Map<Integer, User> users;
    public UserService() {
        users = new HashMap<>();
    }

    public User addUser(User user) {
        users.put(user.getId(), user);
        return user;
    }

    public User getUser(Integer id) {
        return users.get(id);
    }

    public List<User> getAllUser() {
        return new ArrayList<>(users.values());
    }

    public void deleteUser(Integer idParam) {
        users.remove(idParam);
    }
}
