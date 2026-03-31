package com.broker.broker_auth_service.service;


import com.broker.broker_auth_service.Repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import com.broker.broker_auth_service.entity.User;
import com.broker.broker_auth_service.Utility.JwtUtility;

@Service
@RequiredArgsConstructor
public class UserService {

    private final UserRepository userRepository;

    private final PasswordEncoder passwordEncoder;

    public User save(User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

//    public User findByUsername(String username){
//        return userRepository.findByUsername(username).
//                orElseThrow(() -> new RuntimeException("User not found"));
//    }
//
    public String login(String username, String password){
        User user = userRepository.findByUsername(username).orElseThrow(() ->
                new RuntimeException("User not found"));

        if(!passwordEncoder.matches(password,user.getPassword())){
            throw new RuntimeException("Invalid password");
        }
        return JwtUtility.generateToken(username);
    }

}
