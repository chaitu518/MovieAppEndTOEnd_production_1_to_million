package com.project.repo;

import com.project.exception.UserNotFoundException;
import com.project.model.User;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class UserRepo {
    public static Map<Long, User> users = new HashMap<>();
    public static Long idCounter = 1L;
    public static Optional<User> getUserById(Long id){
        User user = users.getOrDefault(id,null);
        return user == null ? Optional.empty() : Optional.of(user);
    }
    public static User addUser(User user){
        user.setId(idCounter);
        users.put(idCounter,user);
        idCounter++;
        return user;
    }
    public static Optional<User> getUserByEmail(String email)  {
        for(User user : users.values()){
            if(user.getEmail().equals(email)){
                return Optional.of(user);
            }
        }
        return Optional.empty();
    }
    public static void removeUser(User user){
        users.remove(user.getId());
    }
}
