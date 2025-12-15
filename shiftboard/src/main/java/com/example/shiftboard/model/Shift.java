package com.example.shiftboard.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Table(name = "shifts",
        indexes = @Index(columnList = "employeeId,date"))
public class Shift {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    private LocalDate date;
    private LocalTime startTime;
    private LocalTime endTime;
    private Long employeeId;

    public Long getEmployeeId() { return employeeId; }
    public LocalDate getDate() { return date; }
    public LocalTime getStartTime() { return startTime; }
    public LocalTime getEndTime() { return endTime; }

    public void setEmployeeId(Long e) { employeeId = e; }
    public void setDate(LocalDate d) { date = d; }
    public void setStartTime(LocalTime s) { startTime = s; }
    public void setEndTime(LocalTime e) { endTime = e; }
}
