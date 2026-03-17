package com.courseregistration.repository;

import com.courseregistration.model.Enrollment;
import com.courseregistration.model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EnrollmentRepository extends JpaRepository<Enrollment, Long> {
    List<Enrollment> findByStudentOrderByEnrollDateDesc(Student student);

    boolean existsByStudentAndCourseId(Student student, Long courseId);
}
