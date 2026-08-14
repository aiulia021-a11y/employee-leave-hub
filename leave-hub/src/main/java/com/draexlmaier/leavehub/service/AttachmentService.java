package com.draexlmaier.leavehub.service;

import com.draexlmaier.leavehub.entity.Attachment;
import com.draexlmaier.leavehub.repository.AttachmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class AttachmentService {

    @Autowired
    private AttachmentRepository attachmentRepository;

    public List<Attachment> getAllAttachments() {
        return attachmentRepository.findAll();
    }

    public Attachment createAttachment(Attachment attachment) {
        attachment.setUploadedAt(LocalDateTime.now());
        return attachmentRepository.save(attachment);
    }

    public void deleteAttachment(Integer id) {
        attachmentRepository.deleteById(id);
    }
}