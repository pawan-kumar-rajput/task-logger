package com.tasklogger.service;

import com.tasklogger.entity.User;

public interface UserService {
    User findUserByUsername(String username);
}
