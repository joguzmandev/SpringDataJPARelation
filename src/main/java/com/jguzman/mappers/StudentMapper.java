package com.jguzman.mappers;

import com.jguzman.dto.StudentDTO;
import com.jguzman.models.Student;

import java.util.List;
import java.util.Optional;

public class StudentMapper {

    public static StudentDTO toDTO(Student student){

        return student != null ? StudentDTO.builder()
                .id(student.getId())
                .firstName(student.getFirstName())
                .lastName(student.getLastName())
                .documentId(student.getDocumentId())
                .created(student.getCreated())
                .build() : null;

    }

    public static List<StudentDTO> toDTO(List<Student> students){
        return students.stream().map(student ->{
            return StudentDTO.builder()
                    .id(student.getId())
                    .firstName(student.getFirstName())
                    .lastName(student.getLastName())
                    .documentId(student.getDocumentId())
                    .created(student.getCreated())
                    .build();
        }).toList();
    }

    public static Student ToEntity(StudentDTO studentDTO){
        return studentDTO != null ? Student.builder()
                .firstName(studentDTO.getFirstName())
                .lastName(studentDTO.getLastName())
                .documentId(studentDTO.getDocumentId())
                .created(studentDTO.getCreated())
                .build() : null;
    }
}
