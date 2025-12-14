package com.jguzman.models;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@EqualsAndHashCode
@ToString
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
@Table(name="records")
public class Record {

    @Id
    @SequenceGenerator(name = "semester_line_seq", sequenceName = "semester_line_seq", initialValue = 1, allocationSize = 1 )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "semester_line_seq")
    private Long id;

    @ManyToOne(targetEntity = Student.class, fetch = FetchType.LAZY)
    @JoinColumn(name="student_id")
    private Student student;

    @ManyToOne(targetEntity = AcademicCurriculum.class, fetch = FetchType.LAZY)
    @JoinColumn(name="academic_curriculum_id")
    private AcademicCurriculum academicCurriculum;

    @ManyToOne(targetEntity = Course.class, fetch = FetchType.LAZY)
    @JoinColumn(name="course_id")
    private Course course;

    @Column(name="literal_calification")
    private Calification literalCalification;

    @Column(name="numeric_calification")
    private Integer numericCalification;



}
