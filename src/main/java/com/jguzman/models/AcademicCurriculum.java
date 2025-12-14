package com.jguzman.models;
import java.util.List;

import org.hibernate.annotations.ManyToAny;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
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
@Table(name="academic_curriculum")
public class AcademicCurriculum {

    @Id
    @SequenceGenerator(name = "academic_curriculum_seq", sequenceName = "academic_curriculum_seq", 
                        initialValue = 1, allocationSize = 1 )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "academic_curriculum_seq")
    private Long id;

    private String name;

    @ManyToMany(targetEntity = Student.class, mappedBy = "academicCurriculums")
    private List<Student> students;

    @OneToMany(fetch = FetchType.LAZY, mappedBy = "academicCurriculum", targetEntity = Semester.class)
    private List<Semester> semesters;
}
