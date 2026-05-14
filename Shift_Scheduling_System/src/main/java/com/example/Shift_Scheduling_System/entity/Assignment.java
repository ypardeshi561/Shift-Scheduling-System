package com.example.Shift_Scheduling_System.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(
        name = "assignments",
        uniqueConstraints = {
                @UniqueConstraint(
                        columnNames = {"employee_id", "shift_id"}
                )
        }
)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Assignment {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Employee employee;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(nullable = false)
    private Shift shift;
}