package com.draexlmaier.leavehub.service;

import com.draexlmaier.leavehub.entity.LeaveWorkflow;
import com.draexlmaier.leavehub.repository.LeaveWorkflowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class LeaveWorkflowService {

    @Autowired
    private LeaveWorkflowRepository leaveWorkflowRepository;

    public List<LeaveWorkflow> getAllWorkflows() {
        return leaveWorkflowRepository.findAll();
    }

    public LeaveWorkflow createWorkflow(LeaveWorkflow workflow) {
        workflow.setChangedAt(LocalDateTime.now());
        return leaveWorkflowRepository.save(workflow);
    }
}