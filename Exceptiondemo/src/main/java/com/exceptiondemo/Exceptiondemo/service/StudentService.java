package com.exceptiondemo.Exceptiondemo.service;

import com.exceptiondemo.Exceptiondemo.exception.StudentNotFoundException;
import com.exceptiondemo.Exceptiondemo.model.Student;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;




@Service
public class StudentService {
    private static List<Student> students=new ArrayList<>();
    static {
        students.add(new Student(1,"shalini","java"));
        students.add(new Student(2,"reni","c"));
        students.add(new Student(3,"renil","c+"));
    }
    public Student getStudentById(int id){
        return students.stream()
        .filter(s->s.getId()==id)
                .findFirst()
                .orElseThrow(()->new StudentNotFoundException("student with Id"+id+"not found"));

    }
}
