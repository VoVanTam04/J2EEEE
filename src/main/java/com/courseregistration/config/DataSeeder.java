package com.courseregistration.config;

import com.courseregistration.model.Category;
import com.courseregistration.model.Course;
import com.courseregistration.model.Role;
import com.courseregistration.model.Student;
import com.courseregistration.repository.CategoryRepository;
import com.courseregistration.repository.CourseRepository;
import com.courseregistration.repository.RoleRepository;
import com.courseregistration.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.util.Collections;
import java.util.Set;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner initDatabase(RoleRepository roleRepository,
            StudentRepository studentRepository,
            CategoryRepository categoryRepository,
            CourseRepository courseRepository,
            PasswordEncoder passwordEncoder) {
        return args -> {
            // Seed Roles
            Role adminRole = roleRepository.findByName("ROLE_ADMIN")
                    .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_ADMIN")));
            Role studentRole = roleRepository.findByName("ROLE_STUDENT")
                    .orElseGet(() -> roleRepository.save(new Role(null, "ROLE_STUDENT")));

            // Seed Admin User
            if (studentRepository.findByUsername("admin").isEmpty()) {
                Student admin = new Student(null, "admin", passwordEncoder.encode("admin123"), "admin@school.edu",
                        Collections.singleton(adminRole));
                studentRepository.save(admin);
            }

            // Seed Student User
            if (studentRepository.findByUsername("student").isEmpty()) {
                Student student = new Student(null, "student", passwordEncoder.encode("student123"),
                        "student@school.edu", Collections.singleton(studentRole));
                studentRepository.save(student);
            }

            // Seed Categories
            if (categoryRepository.count() == 0) {
                Category cat1 = categoryRepository.save(new Category(null, "Information Technology"));
                Category cat2 = categoryRepository.save(new Category(null, "Business Administration"));
                Category cat3 = categoryRepository.save(new Category(null, "Foreign Languages"));

                // Seed Courses
                courseRepository.save(new Course(null, "Java Programming",
                        "https://via.placeholder.com/300x200?text=Java+Programming", 3, "Dr. Nguyen Van A", cat1));
                courseRepository.save(new Course(null, "Spring Boot Framework",
                        "https://via.placeholder.com/300x200?text=Spring+Boot", 4, "Dr. Tran Thi B", cat1));
                courseRepository.save(new Course(null, "Marketing Basics",
                        "https://via.placeholder.com/300x200?text=Marketing", 2, "Mr. Le Van C", cat2));
                courseRepository.save(new Course(null, "English Communication",
                        "https://via.placeholder.com/300x200?text=English", 3, "Ms. Pham Thi D", cat3));
                courseRepository.save(new Course(null, "Database Management",
                        "https://via.placeholder.com/300x200?text=Database", 4, "Dr. Nguyen Van A", cat1));
                courseRepository.save(new Course(null, "Web Development",
                        "https://via.placeholder.com/300x200?text=Web+Dev", 3, "Dr. Tran Thi B", cat1));
            }
        };
    }
}
