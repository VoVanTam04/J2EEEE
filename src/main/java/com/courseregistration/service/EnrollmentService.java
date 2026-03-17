package com.courseregistration.service;

import com.courseregistration.model.Course;
import com.courseregistration.model.Enrollment;
import com.courseregistration.model.Student;
import com.courseregistration.repository.CourseRepository;
import com.courseregistration.repository.EnrollmentRepository;
import com.courseregistration.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService {

    @Autowired
    private EnrollmentRepository enrollmentRepository;

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private CourseRepository courseRepository;

    public boolean enrollCourse(Long courseId, String username) {
        Optional<Student> studentOpt = studentRepository.findByUsername(username);
        Optional<Course> courseOpt = courseRepository.findById(courseId);

        if (studentOpt.isPresent() && courseOpt.isPresent()) {
            Student student = studentOpt.get();
            Course course = courseOpt.get();

            // Check if already enrolled
            if (enrollmentRepository.existsByStudentAndCourseId(student, courseId)) {
                return false;
            }

            Enrollment enrollment = new Enrollment();
            enrollment.setStudent(student);
            enrollment.setCourse(course);
            enrollment.setEnrollDate(LocalDate.now());

            enrollmentRepository.save(enrollment);
            return true;
        }
        return false;
    }

    public List<Enrollment> getEnrollmentsByUsername(String username) {
        Optional<Student> studentOpt = studentRepository.findByUsername(username);
        if (studentOpt.isPresent()) {
            return enrollmentRepository.findByStudentOrderByEnrollDateDesc(studentOpt.get());
        }
        return List.of();
    }
}
