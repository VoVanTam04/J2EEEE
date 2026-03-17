package com.courseregistration.service;

import com.courseregistration.model.Course;
import com.courseregistration.repository.CourseRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService {
    @Autowired
    private CourseRepository courseRepository;

    public Page<Course> getCourses(int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        return courseRepository.findAll(pageable);
    }

    public Page<Course> searchCourses(String keyword, int page, int size) {
        Pageable pageable = PageRequest.of(page - 1, size);
        return courseRepository.findByNameContainingIgnoreCase(keyword, pageable);
    }

    public List<Course> getAllCourses() {
        return courseRepository.findAll();
    }

    public Optional<Course> getCourseById(Long id) {
        return courseRepository.findById(id);
    }

    public Course saveCourse(Course course) {
        return courseRepository.save(course);
    }

    public void deleteCourse(Long id) {
        courseRepository.deleteById(id);
    }
}
