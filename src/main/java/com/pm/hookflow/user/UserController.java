package com.pm.hookflow.user;

import com.pm.hookflow.user.dto.RegisterRequest;
import com.pm.hookflow.user.dto.RegisterResponse;
import com.pm.hookflow.user.dto.UserResponse;
import io.swagger.v3.oas.annotations.security.SecurityRequirement;
import jakarta.validation.Valid;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/register")
    public RegisterResponse registerUser(@Valid @RequestBody RegisterRequest user) {
        return userService.register(user);
    }

    @GetMapping("/me")
    @SecurityRequirement(name = "bearerAuth")
    public UserResponse getCurrentUser(Authentication authentication) {

        Long userId = (Long) authentication.getPrincipal();

        return userService.getUserById(userId);
    }
}
