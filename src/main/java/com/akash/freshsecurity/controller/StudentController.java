package com.akash.freshsecurity.controller;

import com.akash.freshsecurity.model.student;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
public class StudentController {

    List<student> students= new ArrayList<>(
            List.of(new student(1,"Navin","Java"),
                    new student(2,"Devdeep","Python"))
    );


    @GetMapping("students")
    public List<student> getStudents() {
        return students;
    }
/*
    @GetMapping("token")
    public CsrfToken getToken(HttpServletRequest request) {
        return (CsrfToken) request.getAttribute("_csrf");

    }*/  //----->Disabling CSRF token

    @PostMapping("students")
    public void getStudents(@RequestBody student st) {

        students.add(st);   // first add the student


    }
}
