package com.draexlmaier.leavehub.controller;

import com.draexlmaier.leavehub.entity.LeaveWorkflow;
import com.draexlmaier.leavehub.service.LeaveWorkflowService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/leave-workflows")
public class LeaveWorkflowController {

    @Autowired
    private LeaveWorkflowService leaveWorkflowService;

    @GetMapping
    public List<LeaveWorkflow> getAllWorkflows() {
        return leaveWorkflowService.getAllWorkflows();
    }

    @PostMapping
    public LeaveWorkflow createWorkflow(@RequestBody LeaveWorkflow workflow) {
        return leaveWorkflowService.createWorkflow(workflow);
    }
}