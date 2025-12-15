package com.example.shiftboard.service;

import com.example.shiftboard.model.Shift;
import com.example.shiftboard.repository.ShiftRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ShiftService {

    private final ShiftRepository shiftRepository;

    public ShiftService(ShiftRepository shiftRepository) {
        this.shiftRepository = shiftRepository;
    }

    public List<Shift> getShiftsByDate(LocalDate date) {
        if (date == null) {
            return shiftRepository.findAll();
        }
        return shiftRepository.findByDate(date);
    }

    public List<Shift> getEmployeeShifts(Long employeeId, LocalDate date) {
        if (date == null) {
            return shiftRepository.findByEmployeeId(employeeId);
        }
        return shiftRepository.findByEmployeeIdAndDate(employeeId, date);
    }

    public Shift createShift(Shift shift) {
        return shiftRepository.save(shift);
    }

    // ✅ DELETE
    public void delete(Long id) {
        shiftRepository.deleteById(id);
    }
}
