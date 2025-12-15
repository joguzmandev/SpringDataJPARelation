package com.jguzman;

import java.time.LocalDateTime;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import com.jguzman.models.Student;
import com.jguzman.models.StudentRegistration;
import com.jguzman.repository.StudentRegistrationRepository;
import com.jguzman.repository.StudentRepository;

import jakarta.transaction.Transactional;

@SpringBootApplication
public class SpringDataJpaRelationApplication {

	public static void main(String[] args) {
		SpringApplication.run(SpringDataJpaRelationApplication.class, args);
	}

	// @Bean
	// CommandLineRunner runner(StudentRepository studentRepository, StudentRegistrationRepository registrationRepository){
	// 	return args ->{
	// 		Student student = Student.builder()
	// 			.firstName("Jorge")
	// 			.lastName("Guzman")
	// 			.documentId("00118632728")
	// 			.created(LocalDateTime.now()).build();
			
	// 		studentRepository.save(student);
	// 		System.out.println("Student created " + student);

	// 		StudentRegistration studentRegistration = StudentRegistration.builder()
	// 											.name("101010")
	// 											.student(student).build();
	// 		registrationRepository.save(studentRegistration);

	// 	};
	// }

}
