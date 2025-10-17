package com.exceptiondemo.Exceptiondemo.controller;

import com.exceptiondemo.Exceptiondemo.model.Student;
import com.exceptiondemo.Exceptiondemo.service.StudentService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/student")
public class StudentController {
    private final StudentService service;
    public StudentController(StudentService service){
        this.service=service;
    }
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable int id){
        return service.getStudentById(id);
    }
}
