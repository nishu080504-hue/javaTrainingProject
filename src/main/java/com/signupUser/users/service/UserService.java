package com.signupUser.users.service;

import com.signupUser.users.model.User;
import com.signupUser.users.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public void save(User user){
        userRepository.save(user);
    }
}
