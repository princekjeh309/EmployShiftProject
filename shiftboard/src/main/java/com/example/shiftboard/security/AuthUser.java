package com.example.shiftboard.security;

public class AuthUser {
    private Long userId;
    private String email;
    private String role;
    private Long employeeId;

    public AuthUser(Long userId, String email, String role, Long employeeId) {
        this.userId = userId;
        this.email = email;
        this.role = role;
        this.employeeId = employeeId;
    }

    public Long getUserId() { return userId; }
    public String getEmail() { return email; }
    public String getRole() { return role; }
    public Long getEmployeeId() { return employeeId; }
}
