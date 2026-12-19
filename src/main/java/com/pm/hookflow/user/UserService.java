package com.pm.hookflow.user;

import com.pm.hookflow.exception.DuplicateResourceException;
import com.pm.hookflow.user.dto.RegisterRequest;
import com.pm.hookflow.user.dto.RegisterResponse;
import com.pm.hookflow.user.dto.UserResponse;
import com.pm.hookflow.workspace.dto.WorkspaceRequest;
import com.pm.hookflow.workspace.dto.WorkspaceResponse;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public UserService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    public UserResponse getUserById(Long userId) throws RuntimeException{
        User user = userRepository.findById(userId).orElseThrow(
                ()-> new RuntimeException("User not found"));

        return new UserResponse(user.getId(), user.getName(), user.getEmail());
    }


    public RegisterResponse register(RegisterRequest request){
        if(userRepository.existsByEmail(request.getEmail())){
            throw new DuplicateResourceException("Email already registered");
        }

        String hashedPassword = passwordEncoder.encode(request.getPassword());

        User user = new User();

        user.setName(request.getName());
        user.setEmail(request.getEmail());
        user.setPasswordHash(hashedPassword);
        user.setCreatedAt(Instant.now());

        User savedUser = userRepository.save(user);

        return new RegisterResponse(
                savedUser.getId(),
                savedUser.getName(),
                savedUser.getEmail()
        );
    }




}
