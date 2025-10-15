package com.ro.TUC.controller;

import com.ro.TUC.model.Student;
import com.ro.TUC.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;

import java.io.ByteArrayOutputStream;
import java.time.format.DateTimeFormatter;


@Controller
@RequestMapping("/student") // Only for public viewing
public class StudentController {

    @Autowired
    private StudentService studentService;

    // View student details (admin/student-detail.html)
    @GetMapping("/details/{id}")
    public String viewStudentDetails(@PathVariable Long id, Model model) {
        Student student = studentService.findById(id);
        model.addAttribute("student", student);
        return "admin/student-detail"; // directly call admin Thymeleaf
    }@GetMapping("/details/{id}/export")
    public ResponseEntity<byte[]> exportStudentToExcel(@PathVariable Long id) throws Exception {
        Student student = studentService.findById(id);

        XSSFWorkbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Student Details");

        // Header row
        Row header = sheet.createRow(0);
        String[] columns = {"Field", "Value"};
        for (int i = 0; i < columns.length; i++) {
            Cell cell = header.createCell(i);
            cell.setCellValue(columns[i]);
            CellStyle style = workbook.createCellStyle();
            Font font = workbook.createFont();
            font.setBold(true);
            style.setFont(font);
            cell.setCellStyle(style);
        }

        // Data rows
        DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        String[][] data = {
                {"ID", student.getId().toString()},
                {"Name", student.getName() + " " + student.getSurname()},
                {"Parent Name", student.getParentName()},
                {"Email", student.getEmail()},
                {"Phone", student.getPhoneNumber()},
                {"Parent Phone", student.getParentPhoneNumber()},
                {"Address", student.getAddress()},
                {"Date of Birth", student.getDateOfBirth() != null ? student.getDateOfBirth().format(dtf) : ""},
                {"Join Batch Date", student.getJoinBatchDate() != null ? student.getJoinBatchDate().format(dtf) : ""},
                {"Fees Paid at Admission", student.getFeesPaidAtAdmission() != null ? student.getFeesPaidAtAdmission().toString() : ""},
                {"Batch", student.getBatch() != null ? student.getBatch().getBatchName() : "Not Assigned"},
                {"Description", student.getDescription() != null ? student.getDescription() : ""}
        };

        for (int i = 0; i < data.length; i++) {
            Row row = sheet.createRow(i + 1);
            row.createCell(0).setCellValue(data[i][0]);
            row.createCell(1).setCellValue(data[i][1]);
        }

        // Auto-size columns
        sheet.autoSizeColumn(0);
        sheet.autoSizeColumn(1);

        // Write to byte array
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        workbook.write(bos);
        workbook.close();

        byte[] excelBytes = bos.toByteArray();

        HttpHeaders headers = new HttpHeaders();
        headers.add("Content-Disposition", "attachment; filename=student_" + student.getId() + ".xlsx");

        return ResponseEntity.ok()
                .headers(headers)
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .body(excelBytes);
    }
}