package com.draexlmaier.leavehub.service;

import com.draexlmaier.leavehub.entity.LeaveType;
import com.draexlmaier.leavehub.repository.LeaveTypeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LeaveTypeService {

    @Autowired
    private LeaveTypeRepository leaveTypeRepository;

    public List<LeaveType> getAllLeaveTypes() {
        return leaveTypeRepository.findAll();
    }

    public Optional<LeaveType> getLeaveTypeById(Integer id) {
        return leaveTypeRepository.findById(id);
    }

    public LeaveType createLeaveType(LeaveType leaveType) {
        return leaveTypeRepository.save(leaveType);
    }

    public LeaveType updateLeaveType(Integer id, LeaveType details) {
        LeaveType leaveType = leaveTypeRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("LeaveType not found with id " + id));

        leaveType.setName(details.getName());
        leaveType.setCode(details.getCode());
        leaveType.setRequiresAttachment(details.getRequiresAttachment());
        leaveType.setPaid(details.getPaid());

        return leaveTypeRepository.save(leaveType);
    }

    public void deleteLeaveType(Integer id) {
        leaveTypeRepository.deleteById(id);
    }
}