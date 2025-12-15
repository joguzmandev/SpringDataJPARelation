package com.jguzman.controllers;

import java.util.List;

import com.jguzman.dto.StudentDTO;
import com.jguzman.services.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


@RestController
@RequestMapping("/api/v1/students")
public class StudentController {

    private final StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    @GetMapping
    public ResponseEntity<List<StudentDTO>> getAllStudents(){
        List<StudentDTO> students = studentService.findAll();
        return ResponseEntity.ok(students);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> findById(@PathVariable String id){
        var _id = Long.valueOf(id);
        var result = studentService.findById(_id);
        return result != null ?
                ResponseEntity.ok(result) :
                ResponseEntity.status(HttpStatus.NOT_FOUND).body("Recurso no encontrado.");
    }

    @PostMapping
    public ResponseEntity<?> createStudent(@RequestBody StudentDTO studentDTO){
        return ResponseEntity.ok(this.studentService.save(studentDTO));
    }
//
//
//    @PostMapping("/{idstudent}/registration")
//    public ResponseEntity<?> createRegistration(@PathVariable("idstudent") String idstudent,
//                                                @RequestBody String nameRegistration){
//
//        return ResponseEntity.ok(idstudent + " " + nameRegistration);
//    }

}
