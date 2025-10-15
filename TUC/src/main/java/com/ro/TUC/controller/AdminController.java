package com.ro.TUC.controller;

import com.ro.TUC.model.Batch;
import com.ro.TUC.model.Student;
import com.ro.TUC.service.BatchService;
import com.ro.TUC.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

@Controller
@RequestMapping("/admin")
public class AdminController {

    @Autowired
    private BatchService batchService;

    @Autowired
    private StudentService studentService;



    // Directory where files will be saved
    //private final String UPLOAD_DIR = "uploads/";
    private final String UPLOAD_DIR = "C:/TUC/uploads/";

    // ==================== BATCHES ====================

    // List all batches (dashboard)
    @GetMapping({"", "/", "/batches"})
    public String listBatches(Model model) {
        model.addAttribute("batches", batchService.findAll());
        return "admin/batches";
    }

    @GetMapping("/batches/new")
    public String newBatchForm(Model model) {
        model.addAttribute("batch", new Batch());
        return "admin/batch-form";
    }

    // Save batch (new or edited)
    @PostMapping("/batches/save")
    public String saveBatch(@ModelAttribute Batch batch) {
        batchService.save(batch);
        return "redirect:/admin/batches";
    }

    // Edit batch
    @GetMapping("/batches/edit/{id}")
    public String editBatch(@PathVariable Long id, Model model) {
        model.addAttribute("batch", batchService.findById(id));
        return "admin/batch-form";
    }

    // Delete batch
    @GetMapping("/batches/delete/{id}")
    public String deleteBatch(@PathVariable Long id) {
        batchService.deleteById(id);
        return "redirect:/admin/batches";
    }

    // ==================== STUDENTS ====================

    // List students in a batch
    @GetMapping("/batches/{batchId}/students")
    public String listStudents(@PathVariable Long batchId, Model model) {
        model.addAttribute("batch", batchService.findById(batchId));
        model.addAttribute("students", studentService.findByBatchId(batchId));
        return "admin/students"; // templates/admin/students.html
    }

    // Add new student form
    @GetMapping("/batches/{batchId}/students/new")
    public String newStudentForm(@PathVariable Long batchId, Model model) {
        Student student = new Student();
        student.setBatch(batchService.findById(batchId)); // pre-set batch
        model.addAttribute("student", student);
        model.addAttribute("batches", batchService.findAll()); // allow changing batch
        return "admin/student-form";
    }

    // Edit student form
    @GetMapping("/students/edit/{id}")
    public String editStudent(@PathVariable Long id, Model model) {
        Student student = studentService.findById(id);
        model.addAttribute("student", student);
        model.addAttribute("batches", batchService.findAll()); // allow changing batch
        return "admin/student-form";
    }

    // Save student (new or edited)


    @PostMapping("/students/save")
    public String saveStudent(
            @ModelAttribute Student student,
            @RequestParam("imageFile") MultipartFile imageFile,
            @RequestParam("aadharFile") MultipartFile aadharFile,
            @RequestParam("feesScreenshotFile") MultipartFile feesScreenshotFile
    ) throws IOException {

        if (!imageFile.isEmpty()) {
            String path = saveFile(imageFile, "students");
            student.setImgPath(path);
        }

        if (!aadharFile.isEmpty()) {
            String path = saveFile(aadharFile, "aadhar");
            student.setAadharCardImgPath(path);
        }

        if (!feesScreenshotFile.isEmpty()) {
            String path = saveFile(feesScreenshotFile, "fees");
            student.setFeesPaidScreenshot(path);
        }

        studentService.save(student);
        return "redirect:/admin/batches/" + student.getBatch().getId() + "/students";
    }

    // Delete student
    @GetMapping("/students/delete/{id}")
    public String deleteStudent(@PathVariable Long id) {
        Student student = studentService.findById(id);
        Long batchId = student.getBatch() != null ? student.getBatch().getId() : null;
        studentService.deleteById(id);
        if (batchId != null) return "redirect:/admin/batches/" + batchId + "/students";
        return "redirect:/admin/batches";
    }

    // View student details
    @GetMapping("/students/details/{id}")
    public String viewStudentDetails(@PathVariable Long id, Model model) {
        Student student = studentService.findById(id);
        model.addAttribute("student", student);
        return "admin/student-detail"; // this should match your HTML file name
    }

    // ==================== HELPER METHOD ====================
    private String saveFile(MultipartFile file, String folder) throws IOException {
        if (file.isEmpty()) return null;

        // Create folder if not exists
        File dir = new File(UPLOAD_DIR + folder);
        if (!dir.exists()) dir.mkdirs();

        // Generate unique file name
        String ext = file.getOriginalFilename().substring(file.getOriginalFilename().lastIndexOf("."));
        String filename = UUID.randomUUID().toString() + ext;

        // Save file
        Path path = Paths.get(dir.getAbsolutePath(), filename);
        Files.write(path, file.getBytes());

        // Return relative path to be used in Thymeleaf
        return "uploads/" + folder + "/" + filename;
    }
}