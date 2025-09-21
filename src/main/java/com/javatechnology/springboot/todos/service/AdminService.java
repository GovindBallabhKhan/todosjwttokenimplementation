package com.javatechnology.springboot.todos.service;

import com.javatechnology.springboot.todos.response.UserResponse;

import java.util.List;

public interface AdminService {

    List<UserResponse> getAllUsers();
    UserResponse promoteToAdmin(long id);
    void deleteNonAdminUser(long id);
}
