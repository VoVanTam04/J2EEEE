package com.courseregistration.controller;

import com.courseregistration.model.Enrollment;
import com.courseregistration.service.EnrollmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.oauth2.core.user.OAuth2User;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.util.List;

@Controller
public class EnrollmentController {

    @Autowired
    private EnrollmentService enrollmentService;

    private String getCurrentUsername(Authentication authentication) {
        if (authentication.getPrincipal() instanceof OAuth2User oauth2User) {
            String username = oauth2User.getAttribute("username");
            if (username != null) {
                return username;
            }
        }
        return authentication.getName();
    }

    @PostMapping("/enroll/{id}")
    public String enrollCourse(@PathVariable("id") Long courseId, Authentication authentication,
            RedirectAttributes redirectAttributes) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        String username = getCurrentUsername(authentication);
        boolean success = enrollmentService.enrollCourse(courseId, username);

        if (success) {
            redirectAttributes.addFlashAttribute("message", "Successfully enrolled in the course!");
        } else {
            redirectAttributes.addFlashAttribute("error", "You are already enrolled or course not found.");
        }

        return "redirect:/home";
    }

    @GetMapping("/my-courses")
    public String myCourses(Model model, Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            return "redirect:/login";
        }

        String username = getCurrentUsername(authentication);
        List<Enrollment> enrollments = enrollmentService.getEnrollmentsByUsername(username);
        model.addAttribute("enrollments", enrollments);

        return "my-courses";
    }
}
