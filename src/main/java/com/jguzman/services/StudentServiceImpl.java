package com.jguzman.services;

import com.jguzman.dto.StudentDTO;
import com.jguzman.mappers.StudentMapper;
import com.jguzman.models.Student;
import com.jguzman.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements StudentService{

    private StudentRepository studentRepository;

    public StudentServiceImpl(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @Override
    public List<StudentDTO> findAll() {
        var studentsList = this.studentRepository.findAll();
        return StudentMapper.toDTO(studentsList);
    }

    @Override
    public StudentDTO findById(Long id) {
        var student = this.studentRepository.findById(id);
        if(student.isPresent())
            return StudentMapper.toDTO(student.get());
        return null;
    }

    @Override
    public StudentDTO save(StudentDTO student) {
        student.setCreated(LocalDateTime.now());
        var entity = StudentMapper.ToEntity(student);
        var result = this.studentRepository.save(entity);
        return StudentMapper.toDTO(result);
    }
}
