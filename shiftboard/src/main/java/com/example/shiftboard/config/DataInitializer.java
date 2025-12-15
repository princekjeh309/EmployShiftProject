package com.example.shiftboard.config;

import com.example.shiftboard.model.*;
import com.example.shiftboard.repository.*;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    private final UserRepository userRepo;
    private final EmployeeRepository empRepo;

    public DataInitializer(UserRepository userRepo, EmployeeRepository empRepo) {
        this.userRepo = userRepo;
        this.empRepo = empRepo;
    }

    @Override
    public void run(String... args) {

        if (userRepo.count() == 0) {

            Employee emp = empRepo.save(
                    new Employee("Admin User", "EMP001", "HR")
            );

            userRepo.save(new UserEntity(
                    "hire-me@anshumat.org",
                    "HireMe@2025!",   // ✅ PLAIN PASSWORD
                    Role.ADMIN,
                    null
            ));

            userRepo.save(new UserEntity(
                    "user@company.org",
                    "User@2025!",
                    Role.USER,
                    emp.getId()
            ));

            System.out.println("✅ Default users inserted (plain password)");
        }
    }
}
