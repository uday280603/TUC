package com.ro.TUC.service;

import com.ro.TUC.model.Teacher;
import java.util.List;

public interface TeacherService {
    List<Teacher> findAll();
    Teacher findById(Long id);
    Teacher save(Teacher teacher);
    void deleteById(Long id);
}
