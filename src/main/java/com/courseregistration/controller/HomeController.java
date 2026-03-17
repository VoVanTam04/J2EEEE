package com.courseregistration.controller;

import com.courseregistration.model.Course;
import com.courseregistration.service.CourseService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class HomeController {

    @Autowired
    private CourseService courseService;

    @GetMapping({ "/", "/home" })
    public String home(Model model,
            @RequestParam(name = "page", defaultValue = "1") int page,
            @RequestParam(name = "keyword", required = false) String keyword) {
        int pageSize = 5;
        Page<Course> coursePage;

        if (keyword != null && !keyword.trim().isEmpty()) {
            coursePage = courseService.searchCourses(keyword.trim(), page, pageSize);
            model.addAttribute("keyword", keyword.trim());
        } else {
            coursePage = courseService.getCourses(page, pageSize);
            model.addAttribute("keyword", "");
        }

        model.addAttribute("courses", coursePage.getContent());
        model.addAttribute("currentPage", page);
        model.addAttribute("totalPages", coursePage.getTotalPages());

        return "home";
    }
}
