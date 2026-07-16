package com.taskManager.task_backend.entities;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;
import java.time.LocalTime;

@Entity
@Data
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String titre;
    private LocalDate datePrevue;
    private LocalTime heurePrevue;
    @Enumerated(EnumType.STRING)
    private TaskStatus status=TaskStatus.A_FAIRE;
}
