package com.pm.hookflow.auth;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import org.junit.jupiter.api.Test;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.verifyNoInteractions;
import static org.mockito.Mockito.when;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.pm.hookflow.auth.dto.LoginRequest;
import com.pm.hookflow.exception.GlobalExceptionHandler;
import com.pm.hookflow.user.User;
import com.pm.hookflow.user.UserRepository;

class AuthServiceTest {

    @Test
    void incorrectPasswordDoesNotIssueToken() {
        UserRepository userRepository = mock(UserRepository.class);
        PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
        JwtService jwtService = mock(JwtService.class);
        User user = mock(User.class);

        when(userRepository.findByEmail("user@example.com")).thenReturn(Optional.of(user));
        when(user.getPasswordHash()).thenReturn("stored-hash");
        when(passwordEncoder.matches("wrong-password", "stored-hash")).thenReturn(false);

        AuthService authService = new AuthService(userRepository, passwordEncoder, jwtService);

        assertThrows(BadCredentialsException.class,
                () -> authService.login(new LoginRequest("user@example.com", "wrong-password")));
        verifyNoInteractions(jwtService);
    }

    @Test
    void unknownEmailReturnsSameUnauthorizedResponse() {
        UserRepository userRepository = mock(UserRepository.class);
        PasswordEncoder passwordEncoder = mock(PasswordEncoder.class);
        JwtService jwtService = mock(JwtService.class);
        when(userRepository.findByEmail("missing@example.com")).thenReturn(Optional.empty());

        AuthService authService = new AuthService(userRepository, passwordEncoder, jwtService);

        BadCredentialsException exception = assertThrows(BadCredentialsException.class,
                () -> authService.login(new LoginRequest("missing@example.com", "password")));
        var response = new GlobalExceptionHandler().handleBadCredentials(exception);

        assertEquals(HttpStatus.UNAUTHORIZED, response.getStatusCode());
        assertEquals("Invalid email or password", response.getBody().getMessage());
        assertEquals("Invalid email or password", exception.getMessage());
        verifyNoInteractions(jwtService);
    }
}
