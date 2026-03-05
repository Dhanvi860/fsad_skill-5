package com.klu.springmvc;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class StudentCertificationDiApplication {

    public static void main(String[] args) {

        // Start Spring IoC container
        ApplicationContext context =
                SpringApplication.run(StudentCertificationDiApplication.class, args);

        // Get Student bean from container
        Student student = context.getBean(Student.class);

        // Print output
        System.out.println(student);
    }
}
