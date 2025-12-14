package com.jguzman.models;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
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
@Table(name="semesters")
public class Semester {

    @Id
    @SequenceGenerator(name = "semester_seq", sequenceName = "semester_seq", initialValue = 1, allocationSize = 1 )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "semester_seq")
    private Long id;

    private String name;


    @ManyToOne(targetEntity = AcademicCurriculum.class)
    @JoinColumn(name="academic_curriculum_id")
    private AcademicCurriculum academicCurriculum;
    
    @OneToMany(targetEntity = SemesterLine.class, mappedBy = "semester", fetch = FetchType.LAZY)
    private List<SemesterLine> lines;
}
