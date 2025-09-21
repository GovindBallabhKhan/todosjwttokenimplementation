package com.javatechnology.springboot.todos.service;

import com.javatechnology.springboot.todos.entity.User;
import com.javatechnology.springboot.todos.request.PasswordUpdateRequest;
import com.javatechnology.springboot.todos.response.UserResponse;

public interface UserService {

    UserResponse getUserInfo();
    void deleteUser();
    void updatePassword(PasswordUpdateRequest passwordUpdateRequest);
}
