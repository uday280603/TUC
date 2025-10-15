
package com.ro.TUC.service;

import com.ro.TUC.model.Student;
import java.util.List;

public interface StudentService {

    // Fetch all students
    List<Student> findAll();

    // Fetch students by batch id
    List<Student> findByBatchId(Long batchId);

    // Save or update a student
    Student save(Student student);

    // Find a student by id
    Student findById(Long id);

    // Delete a student by id
    void deleteById(Long id);
}