package com.draexlmaier.leavehub.repository;

import com.draexlmaier.leavehub.entity.LeaveRequest;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveRequestRepository extends JpaRepository<LeaveRequest, Integer> {
}