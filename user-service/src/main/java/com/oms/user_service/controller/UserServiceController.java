package com.oms.user_service.controller;


import com.oms.user_service.dto.UserRequest;
import com.oms.user_service.dto.UserResponse;
import com.oms.user_service.service.UserService;
import com.oms.user_service.service.UserServiceImpl;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController

@RequestMapping("/api/users")
public class UserServiceController {


    private final UserServiceImpl userServiceImpl;

    public UserServiceController(UserServiceImpl userServiceImpl) {
        this.userServiceImpl = userServiceImpl;
    }


    @PostMapping
    public ResponseEntity<UserResponse>  createUser(@Valid @RequestBody UserResponse request){
         UserResponse response =  userServiceImpl.createUser(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<UserResponse>> getAllUser(){
      return ResponseEntity.status(HttpStatus.OK).body(userServiceImpl.getAllUser());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserResponse> getuserbyId(@PathVariable  long id){
        return ResponseEntity.status(HttpStatus.OK).body(userServiceImpl.getUserById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<UserResponse> updateUser(@PathVariable long id, @Valid @RequestBody UserResponse request){

        return ResponseEntity.status(HttpStatus.OK).body(userServiceImpl.updateUser(id, request));

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteUser(@PathVariable Long id) {
        userServiceImpl.deleteUser(id);
        return ResponseEntity.noContent().build();
    }







}

