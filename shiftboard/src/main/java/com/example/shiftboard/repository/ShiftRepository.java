package com.example.shiftboard.repository;

import com.example.shiftboard.model.Shift;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ShiftRepository extends JpaRepository<Shift, Long> {

    List<Shift> findByDate(LocalDate date);

    List<Shift> findByEmployeeId(Long employeeId);

    List<Shift> findByEmployeeIdAndDate(Long employeeId, LocalDate date);
}
