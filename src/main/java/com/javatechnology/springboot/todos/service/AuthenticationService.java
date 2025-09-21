package com.javatechnology.springboot.todos.service;

import com.javatechnology.springboot.todos.request.AuthenticationRequest;
import com.javatechnology.springboot.todos.request.RegisterRequest;
import com.javatechnology.springboot.todos.response.AuthenticationResponse;

public interface AuthenticationService {


    void register(RegisterRequest input) throws Exception;
    AuthenticationResponse login (AuthenticationRequest request);
}
