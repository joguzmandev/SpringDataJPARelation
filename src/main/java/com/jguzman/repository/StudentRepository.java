package com.jguzman.repository;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import com.jguzman.models.Student;

@Repository
public interface StudentRepository extends ListCrudRepository<Student, Long>{

}
