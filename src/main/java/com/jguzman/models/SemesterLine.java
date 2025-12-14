package com.jguzman.models;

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
@Table(name="semester_lines")
public class SemesterLine {

    @Id
    @SequenceGenerator(name = "semester_line_seq", sequenceName = "semester_line_seq", initialValue = 1, allocationSize = 1 )
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "semester_line_seq")
    private Long id;

    private String name;


    @ManyToOne(targetEntity = Semester.class, fetch = FetchType.LAZY)
    @JoinColumn(name="semester_id")
    private Semester semester;


    @ManyToOne(targetEntity = Course.class, fetch = FetchType.LAZY)
    @JoinColumn(name="course_id")
    private Course course;



}
