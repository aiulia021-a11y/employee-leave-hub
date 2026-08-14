package com.draexlmaier.leavehub.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "employee")
@Data
public class Employee {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "empl_id")
    private Integer emplId;

    private String name;
    private String email;
    private String role;

    @ManyToOne
    @JoinColumn(name = "dept_id", nullable = false)
    private Department department;

    @Column(name = "annual_leave_days")
    private Integer annualLeaveDays;

    @Column(name = "available_leave_days")
    private Integer availableLeaveDays;
}