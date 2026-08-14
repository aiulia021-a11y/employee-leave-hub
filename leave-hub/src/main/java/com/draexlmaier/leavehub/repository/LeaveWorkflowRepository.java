package com.draexlmaier.leavehub.repository;

import com.draexlmaier.leavehub.entity.LeaveWorkflow;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveWorkflowRepository extends JpaRepository<LeaveWorkflow, Integer> {
}