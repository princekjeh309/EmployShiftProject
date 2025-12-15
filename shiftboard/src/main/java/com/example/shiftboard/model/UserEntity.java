package com.example.shiftboard.model;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String email;

    @Column(nullable = false)
    private String passwordHash;

    @Enumerated(EnumType.STRING)
    private Role role;

    private Long employeeId;

    public UserEntity() {}

    public UserEntity(String email, String passwordHash,
                      Role role, Long employeeId) {
        this.email = email;
        this.passwordHash = passwordHash;
        this.role = role;
        this.employeeId = employeeId;
    }

    // ===== GETTERS =====
    public Long getId() { return id; }
    public String getEmail() { return email; }
    public String getPasswordHash() { return passwordHash; }
    public Role getRole() { return role; }
    public Long getEmployeeId() { return employeeId; }

    // ===== SETTERS (IMPORTANT) =====
    public void setId(Long id) { this.id = id; }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public void setRole(Role role) {
        this.role = role;
    }

    public void setEmployeeId(Long employeeId) {
        this.employeeId = employeeId;
    }
}
