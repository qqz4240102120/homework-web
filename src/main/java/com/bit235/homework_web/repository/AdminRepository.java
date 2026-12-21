/**
 * Admin data access: in-memory storage for admin accounts
* Name: Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.repository;

import com.bit235.homework_web.model.Admin;
import com.bit235.homework_web.util.PasswordUtil;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
public class AdminRepository {
    private final List<Admin> adminList = new ArrayList<>();

    // Initialize test account: username "1", password "1" (stored as hash)
    public AdminRepository() {
        adminList.add(new Admin(1, "1", PasswordUtil.hashPassword("1")));
    }

    /**
     * Find admin account by username
     * @param username target username
     * @return Admin object if exists
     */
    public Optional<Admin> findByUsername(String username) {
        return adminList.stream()
                .filter(admin -> admin.getUsername().equals(username))
                .findFirst();
    }
}
