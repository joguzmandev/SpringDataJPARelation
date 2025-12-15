package com.jguzman.models;

import java.time.LocalDateTime;
import java.util.List;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Builder
@EqualsAndHashCode
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="students")
public class Student {
    
    @Id
    @SequenceGenerator(name = "student_seq", sequenceName = "student_seq", initialValue = 1, allocationSize = 1 )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "student_seq")
    private Long id;

    @Column(name = "first_name", length = 100)
    private String firstName;

    @Column(name = "last_name", length = 100)
    private String lastName;

    @Column(name = "document_id", columnDefinition = "VARCHAR(11)", nullable = false, unique = true)
    private String documentId;

    @Column(columnDefinition = "TIMESTAMP")
    private LocalDateTime created;

    @OneToOne(targetEntity = StudentRegistration.class, fetch = FetchType.LAZY)
    @JoinColumn(name="student_registration_id")
    private StudentRegistration studentRegistration;

    @ManyToMany(targetEntity = AcademicCurriculum.class, fetch = FetchType.LAZY)
    @JoinTable(
        name="student_academic_curriculum",
        joinColumns = @JoinColumn(name="student_id"),
        inverseJoinColumns = @JoinColumn(name="academic_curriculum_id")
    )
    private List<AcademicCurriculum> academicCurriculums;


    @OneToMany(targetEntity = Record.class, mappedBy = "student", fetch = FetchType.LAZY)
    private List<Record> records;



}
