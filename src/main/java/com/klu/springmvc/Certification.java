package com.klu.springmvc;

import org.springframework.stereotype.Component;
import java.time.LocalDate;

@Component
public class Certification {
    private int id = 200;
    private String name = "Java Basics";
    private LocalDate dateOfCompletion = LocalDate.of(2025, 12, 31);

    public int getId() {
    	return id; 
    	}
    public String getName() { 
    	return name; 
    	}
    public LocalDate getDateOfCompletion() { 
    	return dateOfCompletion; 
    	}

    @Override
    public String toString() {
        return "Certification [id=" + id + ", name=" + name + ", dateOfCompletion=" + dateOfCompletion + "]";
    }
}
