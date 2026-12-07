package com.erp.backend.repository;

import com.erp.backend.dto.CreditRow;
import com.erp.backend.entity.StudentCourse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface StudentCourseRepository extends JpaRepository<StudentCourse, Integer> {

    /*
     * For every student, add up the credits of the selected courses per specialisation.
     * student_courses -> courses -> specialisation_course -> specialisation
     */
    @Query("""
            select new com.erp.backend.dto.CreditRow(
                   sc.student.id, sp.id, sp.name, sp.creditsRequired, sum(c.credits))
            from StudentCourse sc
            join sc.course c
            join SpecialisationCourse spc on spc.course = c
            join spc.specialisation sp
            group by sc.student.id, sp.id, sp.name, sp.creditsRequired
            """)
    List<CreditRow> findCreditsPerSpecialisation();
}
