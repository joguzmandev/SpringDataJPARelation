package com.jguzman.services;

import com.jguzman.dto.StudentDTO;
import com.jguzman.models.Student;

import java.util.List;
import java.util.Optional;

public interface StudentService {

    List<StudentDTO> findAll();
    StudentDTO findById(Long id);
    StudentDTO save(StudentDTO student);
}
