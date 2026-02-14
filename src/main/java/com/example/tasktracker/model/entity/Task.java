package com.example.tasktracker.model.entity;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
@Getter
@Setter
@Entity
@Table(name = "tasks")
public class Task {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @NotBlank
    private String title;
    @NotBlank
    private String description;
    @NotBlank
    private String status; // z.B. OPEN, IN_PROGRESS, DONE
    @NotNull
    private LocalDate dueDate;


    public Task() {}

    public Task(String title, String description, String status, LocalDate dueDate){
        this.title = title;
        this.description = description;
        this.status = status;
        this.dueDate = dueDate;
    }




}
