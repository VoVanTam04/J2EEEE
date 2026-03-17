package com.courseregistration.service;

import com.courseregistration.model.Role;
import com.courseregistration.model.Student;
import com.courseregistration.repository.RoleRepository;
import com.courseregistration.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
public class UserService {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private RoleRepository roleRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public void registerStudent(Student student) {
        student.setPassword(passwordEncoder.encode(student.getPassword()));

        // Define default role STUDENT
        Role role = roleRepository.findByName("ROLE_STUDENT").orElseGet(() -> {
            Role newRole = new Role();
            newRole.setName("ROLE_STUDENT");
            return roleRepository.save(newRole);
        });

        student.setRoles(Collections.singleton(role));
        studentRepository.save(student);
    }

    public boolean usernameExists(String username) {
        return studentRepository.findByUsername(username).isPresent();
    }
}
