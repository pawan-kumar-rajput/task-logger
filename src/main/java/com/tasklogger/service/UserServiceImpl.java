package com.tasklogger.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.tasklogger.entity.User;
import com.tasklogger.repository.UserRepository;
@Service
public class UserServiceImpl implements UserService {
    @Autowired UserRepository userRepository;
    @Override
    public User findUserByUsername(String username) {
        return userRepository.findByUsername(username);
    }
    
}
