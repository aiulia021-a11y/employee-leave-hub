package com.draexlmaier.leavehub.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;
import com.draexlmaier.leavehub.entity.LeaveRequest;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;

@Service
public class PdfService {

    public byte[] generateLeaveRequestPdf(LeaveRequest leaveRequest) {
        Document document = new Document();
        ByteArrayOutputStream out = new ByteArrayOutputStream();

        try {
            PdfWriter.getInstance(document, out);
            document.open();

            Font titleFont = new Font(Font.HELVETICA, 18, Font.BOLD);
            Font labelFont = new Font(Font.HELVETICA, 12, Font.BOLD);
            Font valueFont = new Font(Font.HELVETICA, 12, Font.NORMAL);

            Paragraph title = new Paragraph("Cerere de Concediu", titleFont);
            title.setAlignment(Paragraph.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            document.add(new Paragraph("Angajat: " + leaveRequest.getEmployee().getName(), valueFont));
            document.add(new Paragraph("Email: " + leaveRequest.getEmployee().getEmail(), valueFont));
            document.add(new Paragraph("Departament: " + leaveRequest.getEmployee().getDepartment().getDepartmentName(), valueFont));
            document.add(new Paragraph(" "));

            document.add(new Paragraph("Tip concediu: " + leaveRequest.getLeaveType().getName(), valueFont));
            document.add(new Paragraph("Perioada: " + leaveRequest.getStartDate() + " - " + leaveRequest.getEndDate(), valueFont));
            document.add(new Paragraph("Zile lucratoare: " + leaveRequest.getWorkingDays(), valueFont));
            document.add(new Paragraph("Status: " + leaveRequest.getStatus(), valueFont));
            document.add(new Paragraph("Data crearii: " + leaveRequest.getCreatedAt(), valueFont));

            document.close();
        } catch (DocumentException e) {
            throw new RuntimeException("Eroare la generarea PDF-ului", e);
        }

        return out.toByteArray();
    }
}