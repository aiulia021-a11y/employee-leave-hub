package com.draexlmaier.leavehub.repository;

import com.draexlmaier.leavehub.entity.Attachment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AttachmentRepository extends JpaRepository<Attachment, Integer> {
}