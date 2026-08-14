package com.draexlmaier.leavehub.repository;

import com.draexlmaier.leavehub.entity.LeaveType;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LeaveTypeRepository extends JpaRepository<LeaveType, Integer> {
}