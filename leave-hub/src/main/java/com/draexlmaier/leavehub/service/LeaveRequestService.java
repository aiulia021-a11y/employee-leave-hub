package com.draexlmaier.leavehub.service;

import com.draexlmaier.leavehub.entity.Department;
import com.draexlmaier.leavehub.entity.Employee;
import com.draexlmaier.leavehub.entity.LeaveRequest;
import com.draexlmaier.leavehub.entity.LeaveWorkflow;
import com.draexlmaier.leavehub.repository.EmployeeRepository;
import com.draexlmaier.leavehub.repository.LeaveRequestRepository;
import com.draexlmaier.leavehub.repository.LeaveWorkflowRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class LeaveRequestService {

    @Autowired
    private LeaveRequestRepository leaveRequestRepository;

    @Autowired
    private LeaveWorkflowRepository leaveWorkflowRepository;

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<LeaveRequest> getAllLeaveRequests() {
        return leaveRequestRepository.findAll();
    }

    public Optional<LeaveRequest> getLeaveRequestById(Integer id) {
        return leaveRequestRepository.findById(id);
    }

    @Transactional
    public LeaveRequest createLeaveRequest(LeaveRequest leaveRequest) {
        Integer workingDays = calculateWorkingDays(leaveRequest.getStartDate(), leaveRequest.getEndDate());
        leaveRequest.setWorkingDays(workingDays);
        leaveRequest.setStatus("DRAFT");
        leaveRequest.setCreatedAt(LocalDateTime.now());

        Employee employee = employeeRepository.findById(leaveRequest.getEmployee().getEmplId())
                .orElseThrow(() -> new RuntimeException("Employee not found"));

        if (employee.getAvailableLeaveDays() < workingDays) {
            throw new RuntimeException("Sold insuficient: disponibil " + employee.getAvailableLeaveDays()
                    + " zile, cerute " + workingDays + " zile");
        }

        return leaveRequestRepository.save(leaveRequest);
    }

    @Transactional
    public LeaveRequest updateStatus(Integer id, String newStatus, String comment, Integer changedByEmplId) {
        LeaveRequest leaveRequest = leaveRequestRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("LeaveRequest not found with id " + id));

        String oldStatus = leaveRequest.getStatus();

        if ("REJECTED".equals(newStatus) && (comment == null || comment.isBlank())) {
            throw new RuntimeException("Comentariul este obligatoriu la respingerea unei cereri");
        }

        if ("APPROVED".equals(newStatus)) {
            checkOverlap(leaveRequest);
        }

        leaveRequest.setStatus(newStatus);
        leaveRequestRepository.save(leaveRequest);

        if ("APPROVED".equals(newStatus)) {
            Employee employee = leaveRequest.getEmployee();
            employee.setAvailableLeaveDays(employee.getAvailableLeaveDays() - leaveRequest.getWorkingDays());
            employeeRepository.save(employee);
        }

        Employee changedBy = employeeRepository.findById(changedByEmplId)
                .orElseThrow(() -> new RuntimeException("Employee (changedBy) not found"));

        LeaveWorkflow workflow = new LeaveWorkflow();
        workflow.setLeaveRequest(leaveRequest);
        workflow.setEmployee(changedBy);
        workflow.setOldStatus(oldStatus);
        workflow.setCurrentStatus(newStatus);
        workflow.setChangedAt(LocalDateTime.now());
        leaveWorkflowRepository.save(workflow);

        return leaveRequest;
    }

    public void deleteLeaveRequest(Integer id) {
        leaveRequestRepository.deleteById(id);
    }

    private void checkOverlap(LeaveRequest leaveRequest) {
        Department department = leaveRequest.getEmployee().getDepartment();
        Integer maxAbsent = department.getMaxAbsentEmployees();

        List<LeaveRequest> allApproved = leaveRequestRepository.findAll().stream()
                .filter(lr -> "APPROVED".equals(lr.getStatus()))
                .filter(lr -> lr.getEmployee().getDepartment().getDeptId().equals(department.getDeptId()))
                .filter(lr -> datesOverlap(lr.getStartDate(), lr.getEndDate(),
                        leaveRequest.getStartDate(), leaveRequest.getEndDate()))
                .toList();

        if (allApproved.size() + 1 > maxAbsent) {
            throw new RuntimeException("Suprapunere critica: numarul maxim de angajati absenti simultan ("
                    + maxAbsent + ") ar fi depasit in departamentul " + department.getDepartmentName());
        }
    }

    private boolean datesOverlap(LocalDate start1, LocalDate end1, LocalDate start2, LocalDate end2) {
        return !start1.isAfter(end2) && !start2.isAfter(end1);
    }

    private Integer calculateWorkingDays(LocalDate start, LocalDate end) {
        int days = 0;
        LocalDate date = start;
        while (!date.isAfter(end)) {
            if (date.getDayOfWeek() != DayOfWeek.SATURDAY && date.getDayOfWeek() != DayOfWeek.SUNDAY) {
                days++;
            }
            date = date.plusDays(1);
        }
        return days;
    }
}