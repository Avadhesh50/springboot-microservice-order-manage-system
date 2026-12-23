package com.oms.user_service.controller;


import com.oms.user_service.dto.UserRequest;
import com.oms.user_service.dto.UserResponse;
import com.oms.user_service.entity.User;
import com.oms.user_service.service.UserService;
import jakarta.validation.Valid;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/users")
public class UserServiceController {


    private final UserService userService;

    public UserServiceController(UserService userService) {
        this.userService = userService;
    }


    @PostMapping
    public ResponseEntity<UserResponse>  createUser(@Valid @RequestBody UserRequest request){

         UserResponse response =  userService.createUser(request);

        return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUser(){
      return ResponseEntity.status(HttpStatus.OK).body(userService.getAllUser());
    }



    @GetMapping("api/user/health")
    public String checkHealth(){

        return " User Service UP and Running";
    }





}
