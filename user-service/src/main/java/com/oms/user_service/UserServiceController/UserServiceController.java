package com.oms.user_service.UserServiceController;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserServiceController {

    @GetMapping("api/user/health")
    public String checkHealth(){
        return " User Service UP and Running";
    }

}
