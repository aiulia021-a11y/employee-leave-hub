package com.draexlmaier.leavehub.entity;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Entity
@Table(name = "leave_workflow")
@Data
public class LeaveWorkflow {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "workflow_id")
    private Integer workflowId;

    @ManyToOne
    @JoinColumn(name = "leave_request_id", nullable = false)
    private LeaveRequest leaveRequest;

    @ManyToOne
    @JoinColumn(name = "empl_id", nullable = false)
    private Employee employee;

    @Column(name = "old_status")
    private String oldStatus;

    @Column(name = "current_status")
    private String currentStatus;

    @Column(name = "changed_at")
    private LocalDateTime changedAt;
}