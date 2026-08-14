package com.draexlmaier.leavehub.dto;

import lombok.Data;

@Data
public class StatusUpdateRequest {
    private String status;
    private String comment;
    private Integer changedByEmplId;
}