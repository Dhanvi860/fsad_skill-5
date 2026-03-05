package com.klu.springmvc;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class StudentController {

    private final Student student;

    // Constructor Injection (recommended)
    public StudentController(Student student) {
        this.student = student;
    }

    @GetMapping("/student")
    public Student getStudent() {
        return student;
    }
}
