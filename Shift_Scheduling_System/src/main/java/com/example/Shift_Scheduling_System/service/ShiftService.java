package com.example.Shift_Scheduling_System.service;

import com.example.Shift_Scheduling_System.dto.CreateShiftRequest;
import com.example.Shift_Scheduling_System.entity.Shift;
import com.example.Shift_Scheduling_System.repository.ShiftRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ShiftService {

    @Autowired
    private ShiftRepository shiftRepo;

    public Shift createShift(
            CreateShiftRequest request
    ) {

        if (request.getEndTime()
                .isBefore(request.getStartTime())) {

            throw new RuntimeException(
                    "End time cannot be before start time"
            );
        }

        Shift shift = Shift.builder()
                .date(request.getDate())
                .startTime(request.getStartTime())
                .endTime(request.getEndTime())
                .shiftType(request.getShiftType())
                .build();

        return shiftRepo.save(shift);
    }

    public List<Shift> getAllShifts() {

        return shiftRepo.findAll();
    }
}