package com.bit235.homework_web;

import com.bit235.homework_web.service.AuthService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
public class AuthServiceTest {

    @Autowired
    private AuthService authService;

    @Test
    public void validCredentials_returnTrue() {
        boolean result = authService.validateLogin("1", "1");
        assertTrue(result);
    }

    @Test
    public void wrongPassword_returnFalse() {
        boolean result = authService.validateLogin("1", "wrongpass");
        assertFalse(result);
    }

    @Test
    public void nonExistentUsername_returnFalse() {
        boolean result = authService.validateLogin("nonexistent", "1");
        assertFalse(result);
    }
}
