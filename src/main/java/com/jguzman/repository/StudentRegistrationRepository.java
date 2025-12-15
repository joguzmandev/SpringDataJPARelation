package com.jguzman.repository;

import org.springframework.data.repository.ListCrudRepository;
import org.springframework.stereotype.Repository;

import com.jguzman.models.StudentRegistration;

@Repository
public interface StudentRegistrationRepository extends ListCrudRepository<StudentRegistration, Long> {

}
