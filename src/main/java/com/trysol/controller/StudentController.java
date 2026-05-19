package com.trysol.controller;

import com.trysol.entity.Student;
import com.trysol.model.Response;
import com.trysol.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("students")
public class StudentController {
    @Autowired
    private StudentService studentService;

    @PostMapping
    public Response<?> createStudent(@RequestBody Student student) {
        Student studentCreated = studentService.createStudent(student);
        return Response.builder().data(studentCreated).build();
    }

    @GetMapping
    public Response<?> getAllStudents() {
        return Response.builder()
                .data(studentService.getAllStudents())
                .build();
    }

    @PutMapping("{id}")
    public Response<?> updateStudent(@PathVariable String id, @RequestBody Student student) {
        return Response.builder().data(studentService.updateStudent(id, student)).build();
    }

    @DeleteMapping("{id}")
    public ResponseEntity deletStudent(@PathVariable String id) {
        studentService.deleteStudent(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("{id}")
    public Response<?> getStudentById(@PathVariable String id) {
        return Response.builder().data(studentService.getById(id)).build();
    }


}
