package com.ro.TUC.controller;

import com.ro.TUC.model.Teacher;
import com.ro.TUC.service.TeacherService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/admin/teachers")
public class TeacherController {

    @Autowired
    private TeacherService teacherService;

    // Show all teachers
    @GetMapping
    public String allTeachers(Model model) {
        model.addAttribute("teachers", teacherService.findAll());
        return "admin/teachers";
    }

    // Add teacher form
    @GetMapping("/new")
    public String newTeacherForm(Model model) {
        model.addAttribute("teacher", new Teacher());
        return "admin/teacher-form";
    }

    // Edit teacher
    @GetMapping("/edit/{id}")
    public String editTeacher(@PathVariable Long id, Model model) {
        model.addAttribute("teacher", teacherService.findById(id));
        return "admin/teacher-form";
    }

    // Delete teacher
    @GetMapping("/delete/{id}")
    public String deleteTeacher(@PathVariable Long id) {
        teacherService.deleteById(id);
        return "redirect:/admin/teachers";
    }

    @PostMapping("/save")
    public String saveTeacher(@ModelAttribute Teacher teacher) {
        teacherService.save(teacher);
        return "redirect:/admin/teachers";
    }
}
