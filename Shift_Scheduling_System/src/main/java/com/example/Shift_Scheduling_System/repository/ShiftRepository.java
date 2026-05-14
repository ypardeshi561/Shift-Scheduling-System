package com.example.Shift_Scheduling_System.repository;

import com.example.Shift_Scheduling_System.entity.Shift;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.util.List;

public interface ShiftRepository
        extends JpaRepository<Shift, Long> {

    List<Shift> findByDate(LocalDate date);
}