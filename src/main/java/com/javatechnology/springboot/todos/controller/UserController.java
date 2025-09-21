package com.javatechnology.springboot.todos.controller;


import com.javatechnology.springboot.todos.entity.User;
import com.javatechnology.springboot.todos.request.PasswordUpdateRequest;
import com.javatechnology.springboot.todos.response.UserResponse;
import com.javatechnology.springboot.todos.service.UserService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;


@Tag(name = "User Rest Api Endpoints", description = "Operation related to info about current user")
@RestController
@RequestMapping("/api/users")
public class UserController {


    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }


    @Operation(summary = "User Information", description = "Get Current User Information")
    @ResponseStatus(HttpStatus.OK)
    @GetMapping("/info")
    public UserResponse getUserInfo() {
        return userService.getUserInfo();
    }

    @Operation(summary = "Delete User", description = "Delete Current User Account")
    @ResponseStatus(HttpStatus.OK)
    @DeleteMapping()
    public void deleteUser() {
        userService.deleteUser();
    }



    @Operation(summary = "Password Update", description = "Change User Password after verification")
    @ResponseStatus(HttpStatus.OK)
    @PutMapping("/password")

    public void passwordUpdate(@Valid @RequestBody PasswordUpdateRequest passwordUpdateRequest) throws Exception{
        userService.updatePassword(passwordUpdateRequest);
    }


}
