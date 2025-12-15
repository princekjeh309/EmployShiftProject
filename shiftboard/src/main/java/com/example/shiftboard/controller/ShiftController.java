package com.example.shiftboard.controller;

import com.example.shiftboard.model.Shift;
import com.example.shiftboard.security.AuthUser;
import com.example.shiftboard.service.ShiftService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/shifts")
public class ShiftController {

    private final ShiftService shiftService;

    public ShiftController(ShiftService shiftService) {
        this.shiftService = shiftService;
    }

    // ✅ GET SHIFTS (ADMIN / USER)
    @GetMapping
    public List<Shift> getShifts(
            @RequestParam(name = "date", required = false)
            @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
            LocalDate date,
            @AuthenticationPrincipal AuthUser user) {

        // ADMIN → all shifts (optional date filter)
        if ("ADMIN".equals(user.getRole())) {
            return shiftService.getShiftsByDate(date);
        }

        // USER → only his shifts
        return shiftService.getEmployeeShifts(user.getEmployeeId(), date);
    }

    // ✅ CREATE SHIFT (ADMIN ONLY)
    @PostMapping
    public Shift createShift(@RequestBody Shift shift,
                             @AuthenticationPrincipal AuthUser user) {

        if (!"ADMIN".equals(user.getRole())) {
            throw new RuntimeException("Access denied");
        }

        // 🔒 SAFETY CHECK (VERY IMPORTANT)
        if (shift.getEmployeeId() == null || shift.getEmployeeId() <= 0) {
            throw new RuntimeException("Employee must be selected");
        }

        if (shift.getDate() == null) {
            throw new RuntimeException("Date is required");
        }

        if (shift.getStartTime() == null || shift.getEndTime() == null) {
            throw new RuntimeException("Start & End time required");
        }

        return shiftService.createShift(shift);
    }

    // ✅ DELETE SHIFT (ADMIN ONLY)
    @DeleteMapping("/{id}")
    public void deleteShift(@PathVariable Long id,
                            @AuthenticationPrincipal AuthUser user) {

        if (!"ADMIN".equals(user.getRole())) {
            throw new RuntimeException("Access denied");
        }

        shiftService.delete(id);
    }
}
