package com.courseregistration.controller;

import com.courseregistration.model.Student;
import com.courseregistration.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class RegisterController {

    @Autowired
    private UserService userService;

    @GetMapping("/register")
    public String showRegistrationForm(Model model) {
        model.addAttribute("student", new Student());
        return "register";
    }

    @PostMapping("/register")
    public String processRegistration(@ModelAttribute("student") Student student, Model model) {
        if (userService.usernameExists(student.getUsername())) {
            model.addAttribute("error", "Username is already taken.");
            return "register";
        }

        userService.registerStudent(student);
        return "redirect:/login?registered=true";
    }
}
