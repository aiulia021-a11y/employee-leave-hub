package com.draexlmaier.leavehub.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "leave_type")
@Data
public class LeaveType {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "leave_type_id")
    private Integer leaveTypeId;

    private String name;
    private String code;

    @Column(name = "requires_attachment")
    private Boolean requiresAttachment;

    private Boolean paid;
}