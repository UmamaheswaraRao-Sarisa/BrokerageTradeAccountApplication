package com.broker.broker_auth_service.Controller;

import com.broker.broker_auth_service.DTO.LoginRequest;
import com.broker.broker_auth_service.DTO.LoginResponse;
import com.broker.broker_auth_service.entity.User;
import com.broker.broker_auth_service.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {

    private final UserService userService;

    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userService.save(user);
    }

    @GetMapping("/test")
    public String test(){
        return "Auth Service Working!";
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest request){

        String token = userService.login(request.getUsername(), request.getPassword());

        return new LoginResponse(token);
    }

}
