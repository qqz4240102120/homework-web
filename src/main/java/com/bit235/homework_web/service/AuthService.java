/**
 * Authentication service: login validation and password check logic
 * Name: Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.service;

import com.bit235.homework_web.model.Admin;
import com.bit235.homework_web.repository.AdminRepository;
import com.bit235.homework_web.util.PasswordUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class AuthService {

    @Autowired
    private AdminRepository adminRepository;

    /**
     * Validate login credentials with hashed password comparison
     * @param username input username
     * @param password input plain text password
     * @return true if credentials are valid
     */
    public boolean validateLogin(String username, String password) {
        Optional<Admin> adminOpt = adminRepository.findByUsername(username);
        if (adminOpt.isEmpty()) {
            return false;
        }
        Admin admin = adminOpt.get();
        String inputHash = PasswordUtil.hashPassword(password);
        return admin.getPasswordHash().equals(inputHash);
    }
}
