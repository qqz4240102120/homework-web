/**
 * Admin entity: stores admin account information
* Name: Qiu QuanZhang
 * Student ID: S1580571
 */
package com.bit235.homework_web.model;

public class Admin {
    private Integer id;
    private String username;
    private String passwordHash;

    public Admin() {}

    public Admin(Integer id, String username, String passwordHash) {
        this.id = id;
        this.username = username;
        this.passwordHash = passwordHash;
    }

    public Integer getId() { return id; }
    public void setId(Integer id) { this.id = id; }
    public String getUsername() { return username; }
    public void setUsername(String username) { this.username = username; }
    public String getPasswordHash() { return passwordHash; }
    public void setPasswordHash(String passwordHash) { this.passwordHash = passwordHash; }
}
