package com.rs.user.service.services;

import com.rs.user.service.entities.User;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface UserService {

    //Save all users
    User saveUsers(User user);

    //Get all users
    List<User> getAllUser();

    //Get user by userID
    User getUser(String id);
}
