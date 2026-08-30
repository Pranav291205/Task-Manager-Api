package com.example.task.manager.service;

import com.example.task.manager.dto.auth.RegisterRequest;
import com.example.task.manager.entity.User;
import com.example.task.manager.enums.Role;
import com.example.task.manager.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository,
                           PasswordEncoder passwordEncoder){
            this.userRepository=userRepository;
            this.passwordEncoder=passwordEncoder;
        }
    public String register(RegisterRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException(("Email already exists"));
        }
        User user = new User();
        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPassword(
                passwordEncoder.encode(request.getPassword()));
        user.setRole(Role.MEMBER);
        userRepository.save(user);
        return "user registered successfully";
    }
}
