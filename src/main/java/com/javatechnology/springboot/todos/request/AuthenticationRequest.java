package com.javatechnology.springboot.todos.request;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;

public class AuthenticationRequest {

    @NotEmpty(message = "Email is manadatory")
    @Email(message = "Invalid email format")
    private String email;


    @NotEmpty(message = "password is manadatory")
    @Size(min = 5, max = 30, message = "password must be  at least  5 character long")
    private String password;

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}
